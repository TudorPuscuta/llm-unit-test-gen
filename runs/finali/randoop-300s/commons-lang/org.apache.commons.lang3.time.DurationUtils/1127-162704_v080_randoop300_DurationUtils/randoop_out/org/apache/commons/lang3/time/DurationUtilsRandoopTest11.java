package org.apache.commons.lang3.time;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DurationUtilsRandoopTest11 {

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
    public void test5501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5501");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test5502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5502");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test5503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5503");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass12 = duration11.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test5504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5504");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test5505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5505");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5506");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test5507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5507");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test5508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5508");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
    }

    @Test
    public void test5509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5509");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test5510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5510");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test5511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5511");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test5512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5512");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5513");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test5514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5514");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test5515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5515");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5516");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test5517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5517");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test5518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5518");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test5519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5519");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        java.lang.Class<?> wildcardClass11 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test5520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5520");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration13);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test5521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5521");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test5522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5522");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100000 + "'", int3 == 100000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test5523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5523");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test5524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5524");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long15 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 10000L + "'", long15 == 10000L);
    }

    @Test
    public void test5525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5525");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test5526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5526");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test5527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5527");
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
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(duration15);
    }

    @Test
    public void test5528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5528");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test5529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5529");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test5530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5530");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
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
    public void test5531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5531");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000000 + "'", int7 == 10000000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test5532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5532");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1L) + "'", long4 == (-1L));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5533");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration12);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test5534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5534");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test5535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5535");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test5536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5536");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test5537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5537");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test5538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5538");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000 + "'", int4 == 97000);
    }

    @Test
    public void test5539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5539");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test5540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5540");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test5541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5541");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
    }

    @Test
    public void test5542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5542");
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
        int int16 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test5543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5543");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 100);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5544");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test5545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5545");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test5546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5546");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test5547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5547");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test5548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5548");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test5549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5549");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '4');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5550");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test5551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5551");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test5552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5552");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test5553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5553");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertNotNull(duration13);
    }

    @Test
    public void test5554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5554");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test5555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5555");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
    public void test5556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5556");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test5557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5557");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test5558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5558");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test5559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5559");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test5560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5560");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 32L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5561");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test5562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5562");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test5563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5563");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass10 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test5564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5564");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test5565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5565");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10L + "'", long7 == 10L);
    }

    @Test
    public void test5566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5566");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test5567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5567");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1000) + "'", int3 == (-1000));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test5568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5568");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35000 + "'", int6 == 35000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test5569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5569");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5570");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test5571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5571");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5572");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100000L + "'", long7 == 100000L);
    }

    @Test
    public void test5573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5573");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35000 + "'", int7 == 35000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test5574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5574");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test5575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5575");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test5576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5576");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
    }

    @Test
    public void test5577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5577");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test5578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5578");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test5579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5579");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5580");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test5581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5581");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5582");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test5583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5583");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test5584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5584");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test5585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5585");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test5586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5586");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
    }

    @Test
    public void test5587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5587");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test5588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5588");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        java.time.Duration duration16 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        boolean boolean17 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
        org.junit.Assert.assertNotNull(duration16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test5589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5589");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass11 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test5590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5590");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
    }

    @Test
    public void test5591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5591");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test5592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5592");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass9 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test5593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5593");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test5594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5594");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test5595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5595");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
    }

    @Test
    public void test5596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5596");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000L + "'", long6 == 97000L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test5597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5597");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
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
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test5598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5598");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test5599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5599");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test5600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5600");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5601");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test5602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5602");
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
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration13);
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
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 10000L + "'", long14 == 10000L);
    }

    @Test
    public void test5603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5603");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1000 + "'", int9 == 1000);
    }

    @Test
    public void test5604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5604");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5605");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1000L) + "'", long6 == (-1000L));
    }

    @Test
    public void test5606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5606");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test5607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5607");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(duration13);
    }

    @Test
    public void test5608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5608");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 32000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32000000000L + "'", long3 == 32000000000L);
    }

    @Test
    public void test5609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5609");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test5610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5610");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000000L + "'", long4 == 10000000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000000L + "'", long6 == 10000000L);
    }

    @Test
    public void test5611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5611");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 32000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test5612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5612");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test5613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5613");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 35000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000000000L + "'", long3 == 35000000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2147483647 + "'", int4 == 2147483647);
    }

    @Test
    public void test5614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5614");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.lang.Class<?> wildcardClass12 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test5615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5615");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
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
    public void test5616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5616");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1000000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000000000L + "'", long3 == 1000000000L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test5617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5617");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test5618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5618");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test5619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5619");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test5620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5620");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test5621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5621");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test5622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5622");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test5623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5623");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100000 + "'", int7 == 100000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100000 + "'", int8 == 100000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test5624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5624");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000 + "'", int4 == 100000);
    }

    @Test
    public void test5625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5625");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 52000L + "'", long9 == 52000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 52000L + "'", long10 == 52000L);
    }

    @Test
    public void test5626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5626");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test5627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5627");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test5628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5628");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100000L + "'", long9 == 100000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test5629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5629");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test5630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5630");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5631");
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
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test5632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5632");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test5633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5633");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100000L + "'", long4 == 100000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test5634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5634");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("hi!", temporalUnit1, 32000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5635");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test5636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5636");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
    }

    @Test
    public void test5637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5637");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
    }

    @Test
    public void test5638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5638");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1000000 + "'", int6 == 1000000);
    }

    @Test
    public void test5639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5639");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10L + "'", long12 == 10L);
    }

    @Test
    public void test5640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5640");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test5641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5641");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test5642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5642");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test5643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5643");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test5644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5644");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) ' ');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32000L + "'", long4 == 32000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32000 + "'", int5 == 32000);
    }

    @Test
    public void test5645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5645");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test5646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5646");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test5647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5647");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test5648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5648");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test5649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5649");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test5650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5650");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test5651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5651");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test5652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5652");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test5653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5653");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        java.time.Duration duration16 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
        int int17 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
        org.junit.Assert.assertNotNull(duration16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test5654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5654");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test5655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5655");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 10);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test5656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest11.test5656");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }
}

