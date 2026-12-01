package org.apache.commons.lang3.time;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DurationUtilsRandoopTest3 {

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
    public void test1501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1501");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 35L + "'", long12 == 35L);
    }

    @Test
    public void test1502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1502");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1503");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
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
    public void test1504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1504");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000 + "'", int3 == 52000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52000 + "'", int5 == 52000);
    }

    @Test
    public void test1505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1505");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1506");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35000L + "'", long5 == 35000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35000L + "'", long6 == 35000L);
    }

    @Test
    public void test1507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1507");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test1508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1508");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1509");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1510");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1511");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1512");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 2147483647);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1513");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        boolean boolean15 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int16 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test1514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1514");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1515");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 32L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1516");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1517");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1518");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1519");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1520");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1521");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
    }

    @Test
    public void test1522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1522");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1523");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
    }

    @Test
    public void test1524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1524");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test1525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1525");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1526");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1527");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1528");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1529");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1530");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
    }

    @Test
    public void test1531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1531");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1532");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1533");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000000000L + "'", long4 == 10000000000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1534");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1535");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1536");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test1537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1537");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1538");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test1539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1539");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1540");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1541");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1542");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1543");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
    }

    @Test
    public void test1544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1544");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 2147483647000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
    }

    @Test
    public void test1545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1545");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.lang.Class<?> wildcardClass12 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1546");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 1000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1547");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1548");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35L + "'", long5 == 35L);
    }

    @Test
    public void test1549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1549");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 52000000L + "'", long4 == 52000000L);
    }

    @Test
    public void test1550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1550");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97000000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
    }

    @Test
    public void test1551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1551");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1552");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1553");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1554");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1555");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35000L + "'", long7 == 35000L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1556");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000000L + "'", long7 == 10000000L);
    }

    @Test
    public void test1557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1557");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1558");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1559");
        java.time.Duration duration0 = null;
        java.time.Duration duration1 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration0);
        int int2 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration1);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration1);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration1);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration1);
        org.junit.Assert.assertNotNull(duration1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1560");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
    }

    @Test
    public void test1561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1561");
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
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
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
    public void test1562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1562");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10L + "'", long9 == 10L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1563");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1564");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1565");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(32000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1566");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1567");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1568");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32L + "'", long4 == 32L);
    }

    @Test
    public void test1569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1569");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1570");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000000000L + "'", long4 == 10000000000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000000000L + "'", long5 == 10000000000L);
    }

    @Test
    public void test1571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1571");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1572");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000000000L + "'", long3 == 35000000000L);
    }

    @Test
    public void test1573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1573");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1574");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1575");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        java.lang.Class<?> wildcardClass12 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1576");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test1577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1577");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test1578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1578");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1579");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 1000000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test1580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1580");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass11 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1581");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1582");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1583");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test1584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1584");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1585");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }

    @Test
    public void test1586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1586");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1587");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 97000000L + "'", long8 == 97000000L);
    }

    @Test
    public void test1588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1588");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1589");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 97000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1590");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1591");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test1592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1592");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1593");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1594");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test1595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1595");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test1596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1596");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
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
    public void test1597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1597");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1598");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1599");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1600");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1601");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1602");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1603");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1604");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1605");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1606");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1607");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
    }

    @Test
    public void test1608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1608");
        java.util.concurrent.TimeUnit timeUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.toDuration(35000000000L, timeUnit1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: timeUnit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1609");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1610");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1611");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1612");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1613");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35000L + "'", long10 == 35000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test1614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1614");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1615");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1616");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1617");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1618");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1619");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.lang.Class<?> wildcardClass11 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1620");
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
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test1621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1621");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1622");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1623");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1624");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        java.lang.Class<?> wildcardClass14 = duration11.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test1625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1625");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass15 = duration3.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test1626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1626");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1627");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1628");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test1629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1629");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1630");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1631");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1632");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test1633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1633");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 97000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1634");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test1635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1635");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1636");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1637");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1638");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 32000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1639");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1640");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1641");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1642");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1643");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1644");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1645");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test1646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1646");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1647");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1648");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1649");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1650");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1651");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000000L + "'", long3 == 1000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000000L + "'", long5 == 1000000L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1652");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1653");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1654");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1655");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1656");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) -1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1000L) + "'", long3 == (-1000L));
    }

    @Test
    public void test1657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1657");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1658");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1659");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35000 + "'", int8 == 35000);
    }

    @Test
    public void test1660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1660");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1661");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000000000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1662");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1663");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1664");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test1665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1665");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 35000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test1666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1666");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1667");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000000 + "'", int4 == 1000000);
    }

    @Test
    public void test1668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1668");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1669");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100000 + "'", int3 == 100000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1670");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1671");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1672");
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
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration10);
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
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test1673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1673");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
    }

    @Test
    public void test1674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1674");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test1675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1675");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass11 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1676");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1677");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000000 + "'", int3 == 52000000);
    }

    @Test
    public void test1678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1678");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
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
    public void test1679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1679");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test1680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1680");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1681");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
    }

    @Test
    public void test1682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1682");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1000 + "'", int6 == 1000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1683");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1684");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1685");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 97000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1686");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000 + "'", int4 == 52000);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1687");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35000 + "'", int7 == 35000);
    }

    @Test
    public void test1688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1688");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test1689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1689");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test1690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1690");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test1691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1691");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 100000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test1692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1692");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1000L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1693");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.lang.Class<?> wildcardClass11 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1694");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1695");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test1696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1696");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1697");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1698");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1699");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52000 + "'", int7 == 52000);
    }

    @Test
    public void test1700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1700");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
    }

    @Test
    public void test1701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1701");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1702");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1703");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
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
    public void test1704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1704");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 1000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000000000 + "'", int3 == 1000000000);
    }

    @Test
    public void test1705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1705");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1706");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1707");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1708");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1709");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1710");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1711");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1712");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
    }

    @Test
    public void test1713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1713");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test1714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1714");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
    }

    @Test
    public void test1715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1715");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1716");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1717");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1718");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test1719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1719");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1720");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1721");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test1722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1722");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1723");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35L + "'", long8 == 35L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1724");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass9 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1725");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35000000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000000L + "'", long4 == 35000000L);
    }

    @Test
    public void test1726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1726");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1727");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1728");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1729");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test1730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1730");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 100);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1731");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1732");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1733");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 0);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1734");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1735");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.lang.Class<?> wildcardClass9 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1736");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1737");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1738");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) ' ');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1739");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1740");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test1741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1741");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
    }

    @Test
    public void test1742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1742");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1743");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000000L + "'", long6 == 10000000L);
    }

    @Test
    public void test1744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1744");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test1745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1745");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1746");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1747");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1748");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1749");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1750");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1751");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test1752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1752");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1753");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1754");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1755");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000L + "'", long3 == 97000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1756");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1757");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
    }

    @Test
    public void test1758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1758");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test1759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1759");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test1760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1760");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1761");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1762");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1763");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (-1));
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1764");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1765");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1766");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1767");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1768");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1769");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test1770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1770");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1771");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test1772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1772");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000 + "'", int3 == 52000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1773");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1774");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test1775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1775");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test1776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1776");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1777");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1778");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1779");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1780");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1781");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.lang.Class<?> wildcardClass11 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1782");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1783");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1784");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1785");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1786");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1787");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1788");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test1789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1789");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1790");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test1791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1791");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1792");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test1793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1793");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10L + "'", long5 == 10L);
    }

    @Test
    public void test1794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1794");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1795");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1796");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1797");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1798");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1799");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1800");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1801");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1802");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000 + "'", int4 == 52000);
    }

    @Test
    public void test1803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1803");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1804");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1805");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1806");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test1807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1807");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1808");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 97000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1809");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1810");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1811");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 52000000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test1812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1812");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
    }

    @Test
    public void test1813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1813");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000 + "'", int3 == 52000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 52000L + "'", long4 == 52000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1814");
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
        long long16 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10000L + "'", long16 == 10000L);
    }

    @Test
    public void test1815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1815");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1816");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
    }

    @Test
    public void test1817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1817");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1818");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1819");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10000000L + "'", long3 == 10000000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1820");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1821");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1822");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
    }

    @Test
    public void test1823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1823");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test1824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1824");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1825");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97L + "'", long6 == 97L);
    }

    @Test
    public void test1826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1826");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1827");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100000 + "'", int3 == 100000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000L + "'", long4 == 100000L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1828");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1829");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1830");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test1831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1831");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1832");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1833");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1834");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1835");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1836");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 1000000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1837");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35000000L + "'", long6 == 35000000L);
    }

    @Test
    public void test1838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1838");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1839");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1840");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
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
    public void test1841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1841");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1842");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1843");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1844");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1845");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1846");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100000L + "'", long9 == 100000L);
    }

    @Test
    public void test1847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1847");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1848");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97000000 + "'", int5 == 97000000);
    }

    @Test
    public void test1849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1849");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1850");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1851");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1852");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test1853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1853");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1854");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test1855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1855");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000000 + "'", int3 == 1000000);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1856");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
    }

    @Test
    public void test1857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1857");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1858");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test1859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1859");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1860");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1861");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1862");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1863");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
    }

    @Test
    public void test1864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1864");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32000L + "'", long3 == 32000L);
    }

    @Test
    public void test1865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1865");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1866");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 1000L + "'", long10 == 1000L);
    }

    @Test
    public void test1867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1867");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1868");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1869");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1870");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test1871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1871");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1872");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test1873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1873");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test1874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1874");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test1875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1875");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
    }

    @Test
    public void test1876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1876");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1877");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1878");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1879");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35L + "'", long3 == 35L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1880");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test1881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1881");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1882");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1883");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1884");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test1885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1885");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1886");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean16 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test1887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1887");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1888");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1889");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1890");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, (long) 100000000);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1891");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
    }

    @Test
    public void test1892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1892");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1893");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1894");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1895");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1896");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1000L) + "'", long6 == (-1000L));
    }

    @Test
    public void test1897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1897");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1898");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1899");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1900");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test1901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1901");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1902");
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
        java.lang.Class<?> wildcardClass12 = duration8.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1903");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test1904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1904");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass13 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1905");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1906");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1907");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test1908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1908");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test1909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1909");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1910");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1911");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10L + "'", long9 == 10L);
    }

    @Test
    public void test1912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1912");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.lang.Class<?> wildcardClass11 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1913");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1914");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1915");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52000 + "'", int8 == 52000);
    }

    @Test
    public void test1916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1916");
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
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int16 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration17 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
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
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(duration17);
    }

    @Test
    public void test1917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1917");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
    }

    @Test
    public void test1918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1918");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test1919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1919");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000000L + "'", long6 == 97000000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 97000000L + "'", long7 == 97000000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 97000000L + "'", long8 == 97000000L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test1920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1920");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1921");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000000 + "'", int8 == 10000000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000000L + "'", long9 == 10000000L);
    }

    @Test
    public void test1922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1922");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2147483647 + "'", int4 == 2147483647);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1923");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1924");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1925");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1000 + "'", int9 == 1000);
    }

    @Test
    public void test1926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1926");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1927");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000000 + "'", int7 == 1000000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000000 + "'", int8 == 1000000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1928");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97L + "'", long3 == 97L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1929");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1930");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1931");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1932");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
    }

    @Test
    public void test1933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1933");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1934");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1935");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1936");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 32L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1937");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1938");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.lang.Class<?> wildcardClass11 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1939");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1940");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test1941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1941");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1942");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1943");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test1944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1944");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1945");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1946");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1947");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1948");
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
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration16 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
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
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(duration16);
    }

    @Test
    public void test1949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1949");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1950");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) ' ');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32L + "'", long4 == 32L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
    }

    @Test
    public void test1951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1951");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
    }

    @Test
    public void test1952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1952");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
    }

    @Test
    public void test1953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1953");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '4');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1954");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000000 + "'", int7 == 1000000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000000 + "'", int8 == 1000000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1955");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 2147483647L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1956");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass11 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1957");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
    }

    @Test
    public void test1958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1958");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1959");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1960");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1961");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass11 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1962");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1000L));
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1963");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1964");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1L));
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1965");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test1966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1966");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1000 + "'", int6 == 1000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test1967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1967");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test1968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1968");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1969");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1970");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1971");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass14 = duration3.getClass();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test1972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1972");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1973");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1974");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test1975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1975");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test1976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1976");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test1977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1977");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test1978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1978");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1979");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test1980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1980");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1981");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test1982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1982");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass12 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1983");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1984");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1985");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test1986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1986");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 100000);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test1987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1987");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test1988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1988");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
    }

    @Test
    public void test1989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1989");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test1990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1990");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test1991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1991");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000 + "'", int5 == 35000);
    }

    @Test
    public void test1992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1992");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test1993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1993");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35000 + "'", int3 == 35000);
    }

    @Test
    public void test1994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1994");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test1995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1995");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test1996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1996");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1997");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test1998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1998");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
    }

    @Test
    public void test1999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test1999");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration14);
        long long16 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration14);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 10000L + "'", long16 == 10000L);
    }

    @Test
    public void test2000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest3.test2000");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }
}

