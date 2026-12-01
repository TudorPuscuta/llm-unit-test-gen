package org.apache.commons.lang3.time;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DurationUtilsRandoopTest4 {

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
    public void test2001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2001");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
    }

    @Test
    public void test2002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2002");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2003");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test2004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2004");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test2005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2005");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35000 + "'", int5 == 35000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2006");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000 + "'", int4 == 97000);
    }

    @Test
    public void test2007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2007");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2008");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test2009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2009");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
    }

    @Test
    public void test2010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2010");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2011");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.lang.Class<?> wildcardClass14 = duration7.getClass();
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test2012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2012");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2013");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2014");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
    }

    @Test
    public void test2015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2015");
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
        java.lang.Class<?> wildcardClass16 = duration13.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test2016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2016");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2017");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2018");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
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
    public void test2019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2019");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.lang.Class<?> wildcardClass9 = duration7.getClass();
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
    public void test2020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2020");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2021");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
    }

    @Test
    public void test2022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2022");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35L + "'", long9 == 35L);
    }

    @Test
    public void test2023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2023");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2024");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2025");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 32000);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test2026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2026");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test2027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2027");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2028");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1L + "'", long3 == 1L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2029");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2030");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 97);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000 + "'", int4 == 97000);
    }

    @Test
    public void test2031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2031");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52000 + "'", int7 == 52000);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2032");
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
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test2033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2033");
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
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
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
        org.junit.Assert.assertNotNull(duration13);
    }

    @Test
    public void test2034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2034");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2035");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2036");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2037");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2038");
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
        java.lang.Class<?> wildcardClass13 = duration9.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2039");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2040");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 97000000 + "'", int8 == 97000000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 97000000 + "'", int9 == 97000000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 97000000 + "'", int10 == 97000000);
    }

    @Test
    public void test2041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2041");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2042");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test2043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2043");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2044");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
    }

    @Test
    public void test2045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2045");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2046");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2047");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2048");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
    }

    @Test
    public void test2049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2049");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2050");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test2051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2051");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2052");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2053");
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
        java.lang.Class<?> wildcardClass12 = duration5.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2054");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2055");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2056");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52000 + "'", int8 == 52000);
    }

    @Test
    public void test2057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2057");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2058");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration11);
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
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test2059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2059");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test2060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2060");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + (-1L) + "'", long5 == (-1L));
    }

    @Test
    public void test2061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2061");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 0);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test2062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2062");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 97000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2063");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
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
    public void test2064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2064");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2065");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 2147483647);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test2066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2066");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2067");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2068");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2069");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2070");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2071");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2072");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2073");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2074");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2075");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2076");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test2077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2077");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2078");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test2079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2079");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2080");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2081");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test2082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2082");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
    }

    @Test
    public void test2083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2083");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test2084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2084");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2085");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10L + "'", long8 == 10L);
    }

    @Test
    public void test2086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2086");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass13 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2087");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2088");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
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
    public void test2089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2089");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 100L + "'", long9 == 100L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test2090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2090");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass13 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2091");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test2092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2092");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
    }

    @Test
    public void test2093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2093");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2094");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2095");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2096");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2097");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 32000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32000000L + "'", long4 == 32000000L);
    }

    @Test
    public void test2098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2098");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
    }

    @Test
    public void test2099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2099");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2100");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2101");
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
        java.lang.Class<?> wildcardClass12 = duration8.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2102");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2103");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
    }

    @Test
    public void test2104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2104");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2105");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test2106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2106");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2107");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        java.lang.Class<?> wildcardClass12 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2108");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test2109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2109");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test2110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2110");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2111");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2112");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2113");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass12 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2114");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1000));
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + (-1000L) + "'", long4 == (-1000L));
    }

    @Test
    public void test2115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2115");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test2116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2116");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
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
    public void test2117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2117");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2118");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2119");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 100L + "'", long13 == 100L);
    }

    @Test
    public void test2120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2120");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2121");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 35000L + "'", long5 == 35000L);
    }

    @Test
    public void test2122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2122");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35000000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2123");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2124");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000000 + "'", int5 == 10000000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2125");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass10 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2126");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 2147483647);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2147483647 + "'", int5 == 2147483647);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2127");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass11 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35L + "'", long10 == 35L);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2128");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2129");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test2130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2130");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2131");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2132");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2133");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.lang.Class<?> wildcardClass12 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2134");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test2135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2135");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2136");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test2137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2137");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2138");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2139");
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
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test2140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2140");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
    }

    @Test
    public void test2141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2141");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2142");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass7 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2143");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test2144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2144");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test2145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2145");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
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
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test2146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2146");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 35000L + "'", long9 == 35000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 35000L + "'", long10 == 35000L);
    }

    @Test
    public void test2147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2147");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 2147483647);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2147483647 + "'", int5 == 2147483647);
    }

    @Test
    public void test2148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2148");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration12);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test2149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2149");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration10);
        java.lang.Class<?> wildcardClass12 = duration10.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2150");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 97000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2151");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 35L + "'", long12 == 35L);
    }

    @Test
    public void test2152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2152");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
    }

    @Test
    public void test2153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2153");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) ' ');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32L + "'", long4 == 32L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 32 + "'", int7 == 32);
    }

    @Test
    public void test2154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2154");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test2155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2155");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2156");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test2157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2157");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test2158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2158");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
    }

    @Test
    public void test2159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2159");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52000 + "'", int3 == 52000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 52000L + "'", long4 == 52000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2160");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(duration12);
    }

    @Test
    public void test2161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2161");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2162");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2163");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2164");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2165");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000L + "'", long6 == 97000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2166");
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
        java.lang.Class<?> wildcardClass12 = duration9.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2167");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test2168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2168");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
    public void test2169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2169");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2170");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2171");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2172");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2173");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100 + "'", int7 == 100);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2174");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 32L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 32L + "'", long5 == 32L);
    }

    @Test
    public void test2175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2175");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2176");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 32L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test2177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2177");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2178");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration11);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test2179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2179");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 32000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test2180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2180");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2181");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2182");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 100);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2183");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
    }

    @Test
    public void test2184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2184");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test2185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2185");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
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
    public void test2186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2186");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2187");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test2188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2188");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test2189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2189");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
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
    public void test2190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2190");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2191");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 52000000L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test2192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2192");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2193");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2194");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 100000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2195");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2196");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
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
    public void test2197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2197");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 97000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test2198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2198");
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
        java.time.Duration duration15 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration14);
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
        org.junit.Assert.assertNotNull(duration15);
    }

    @Test
    public void test2199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2199");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2200");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass12 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2201");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2202");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1L + "'", long8 == 1L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2203");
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
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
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
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 10000L + "'", long13 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
    }

    @Test
    public void test2204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2204");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2205");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000L + "'", long3 == 97000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 97000L + "'", long5 == 97000L);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test2206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2206");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2207");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2208");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
    }

    @Test
    public void test2209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2209");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2210");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35L + "'", long4 == 35L);
    }

    @Test
    public void test2211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2211");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2212");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2213");
        java.time.temporal.TemporalUnit temporalUnit1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.get("", temporalUnit1, 35000000000L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: unit");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test2214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2214");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2215");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2216");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 97000000 + "'", int8 == 97000000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 97000000 + "'", int9 == 97000000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2217");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass8 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52000 + "'", int6 == 52000);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000L + "'", long7 == 52000L);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2218");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2219");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2220");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertNotNull(duration7);
    }

    @Test
    public void test2221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2221");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.lang.Class<?> wildcardClass9 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2222");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2223");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test2224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2224");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1L + "'", long6 == 1L);
    }

    @Test
    public void test2225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2225");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test2226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2226");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test2227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2227");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (short) 100);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        java.lang.Class<?> wildcardClass7 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2228");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2229");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 32);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32L + "'", long3 == 32L);
    }

    @Test
    public void test2230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2230");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2231");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 35L + "'", long6 == 35L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2232");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2233");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2234");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2235");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2236");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.lang.Class<?> wildcardClass6 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2237");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2238");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2239");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test2240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2240");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (-1L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1000) + "'", int5 == (-1000));
    }

    @Test
    public void test2241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2241");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2242");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test2243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2243");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2244");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test2245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2245");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test2246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2246");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2247");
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
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration14 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int15 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(duration14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test2248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2248");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 52000000L + "'", long7 == 52000000L);
    }

    @Test
    public void test2249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2249");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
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
    }

    @Test
    public void test2250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2250");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) '#');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2251");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test2252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2252");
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
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        boolean boolean15 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test2253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2253");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2254");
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
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.time.Duration duration13 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long14 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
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
        org.junit.Assert.assertNotNull(duration12);
        org.junit.Assert.assertNotNull(duration13);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 35L + "'", long14 == 35L);
    }

    @Test
    public void test2255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2255");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
    }

    @Test
    public void test2256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2256");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2257");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2258");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test2259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2259");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2260");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2261");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2262");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test2263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2263");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test2264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2264");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2265");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass8 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2266");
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
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10000 + "'", int13 == 10000);
    }

    @Test
    public void test2267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2267");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2268");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2269");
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
        int int16 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test2270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2270");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2271");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2272");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass7 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2273");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2274");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int13 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test2275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2275");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test2276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2276");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
    }

    @Test
    public void test2277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2277");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10L + "'", long10 == 10L);
    }

    @Test
    public void test2278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2278");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 1000L + "'", long8 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2279");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
    }

    @Test
    public void test2280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2280");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2281");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000000000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test2282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2282");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2283");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000L + "'", long3 == 97000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97000L + "'", long4 == 97000L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2284");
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
        boolean boolean14 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration13);
        int int15 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration13);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10000 + "'", int15 == 10000);
    }

    @Test
    public void test2285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2285");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2286");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 10000L + "'", long10 == 10000L);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test2287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2287");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
    }

    @Test
    public void test2288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2288");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
    }

    @Test
    public void test2289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2289");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2290");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test2291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2291");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2292");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 52000000L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2293");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2294");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000000L + "'", long4 == 10000000L);
    }

    @Test
    public void test2295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2295");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2296");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10L + "'", long11 == 10L);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test2297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2297");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2298");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35000L + "'", long7 == 35000L);
    }

    @Test
    public void test2299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2299");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2300");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
    }

    @Test
    public void test2301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2301");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100 + "'", int9 == 100);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test2302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2302");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2303");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2304");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test2305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2305");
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2306");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2307");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test2308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2308");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
    }

    @Test
    public void test2309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2309");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (-1000L));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1000) + "'", int4 == (-1000));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test2310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2310");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 35000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test2311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2311");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test2312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2312");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2147483647 + "'", int3 == 2147483647);
    }

    @Test
    public void test2313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2313");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test2314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2314");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 35L + "'", long7 == 35L);
    }

    @Test
    public void test2315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2315");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2316");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test2317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2317");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1000 + "'", int8 == 1000);
    }

    @Test
    public void test2318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2318");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 35000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000000L + "'", long4 == 35000000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2319");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 32);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 32000L + "'", long3 == 32000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 32000L + "'", long4 == 32000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2320");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass5 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2321");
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
        int int14 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration12);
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10000 + "'", int14 == 10000);
    }

    @Test
    public void test2322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2322");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2323");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2324");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test2325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2325");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 35000L + "'", long4 == 35000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2326");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test2327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2327");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10000 + "'", int4 == 10000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2328");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration10);
        java.lang.Class<?> wildcardClass12 = duration11.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(duration11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2329");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
    }

    @Test
    public void test2330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2330");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test2331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2331");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test2332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2332");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2333");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2334");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration11);
        java.lang.Class<?> wildcardClass13 = duration11.getClass();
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2335");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 97000 + "'", int6 == 97000);
    }

    @Test
    public void test2336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2336");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
    }

    @Test
    public void test2337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2337");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2338");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration11);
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test2339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2339");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
    }

    @Test
    public void test2340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2340");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long10 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 100L + "'", long10 == 100L);
    }

    @Test
    public void test2341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2341");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2342");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 97L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass6 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 97 + "'", int5 == 97);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2343");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 'a');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97000 + "'", int3 == 97000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97000 + "'", int7 == 97000);
    }

    @Test
    public void test2344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2344");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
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
    public void test2345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2345");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100000L + "'", long7 == 100000L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2346");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test2347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2347");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test2348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2348");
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
        int int12 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2349");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test2350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2350");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000000L + "'", long3 == 97000000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97000000 + "'", int4 == 97000000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 97000000L + "'", long6 == 97000000L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 97000000L + "'", long7 == 97000000L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 97000000L + "'", long8 == 97000000L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 97000000L + "'", long9 == 97000000L);
    }

    @Test
    public void test2351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2351");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2352");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 100);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2353");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int12 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10000 + "'", int12 == 10000);
    }

    @Test
    public void test2354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2354");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2355");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2356");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '#');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 35000L + "'", long3 == 35000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35000 + "'", int4 == 35000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35000 + "'", int7 == 35000);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 35000L + "'", long8 == 35000L);
    }

    @Test
    public void test2357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2357");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1L + "'", long7 == 1L);
    }

    @Test
    public void test2358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2358");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2359");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
    }

    @Test
    public void test2360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2360");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2361");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 32000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
    }

    @Test
    public void test2362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2362");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2363");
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
        java.lang.Class<?> wildcardClass12 = duration11.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2364");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2365");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test2366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2366");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2367");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test2368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2368");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test2369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2369");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2370");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test2371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2371");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test2372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2372");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2373");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2374");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
    }

    @Test
    public void test2375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2375");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2376");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2377");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10L + "'", long6 == 10L);
    }

    @Test
    public void test2378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2378");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 52000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000000 + "'", int4 == 52000000);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000000L + "'", long5 == 52000000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52000000 + "'", int8 == 52000000);
    }

    @Test
    public void test2379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2379");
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
        long long17 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration13);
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
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 10000L + "'", long17 == 10000L);
    }

    @Test
    public void test2380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2380");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean10 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + (-1L) + "'", long7 == (-1L));
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + (-1L) + "'", long9 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test2381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2381");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 10000L + "'", long7 == 10000L);
    }

    @Test
    public void test2382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2382");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2383");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) '#');
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2384");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration6);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 100L + "'", long11 == 100L);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test2385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2385");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        java.lang.Class<?> wildcardClass8 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2386");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000L + "'", long3 == 100000L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100000 + "'", int5 == 100000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100000L + "'", long6 == 100000L);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2387");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97000L + "'", long4 == 97000L);
    }

    @Test
    public void test2388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2388");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int11 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10000 + "'", int11 == 10000);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2389");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test2390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2390");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test2391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2391");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2392");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int13 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int14 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test2393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2393");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 2147483647L);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 2147483647L + "'", long3 == 2147483647L);
    }

    @Test
    public void test2394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2394");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(duration11);
    }

    @Test
    public void test2395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2395");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test2396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2396");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        java.lang.Class<?> wildcardClass10 = duration7.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2397");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 100000);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100000000 + "'", int4 == 100000000);
    }

    @Test
    public void test2398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2398");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test2399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2399");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 10000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2400");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.lang.Class<?> wildcardClass7 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2401");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 100L);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test2402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2402");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
    }

    @Test
    public void test2403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2403");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2404");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 32000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test2405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2405");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 100L + "'", long4 == 100L);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
    }

    @Test
    public void test2406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2406");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration8);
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
    public void test2407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2407");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test2408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2408");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) '4');
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 52000L + "'", long3 == 52000L);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 52000L + "'", long5 == 52000L);
    }

    @Test
    public void test2409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2409");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 100000000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100000000000L + "'", long3 == 100000000000L);
    }

    @Test
    public void test2410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2410");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 1000);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2411");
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
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test2412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2412");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 100000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2413");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
    }

    @Test
    public void test2414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2414");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2415");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2416");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 1000L + "'", long6 == 1000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2417");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2418");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean9 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass10 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2419");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test2420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2420");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2421");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 10000L + "'", long8 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2422");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 52000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52000 + "'", int4 == 52000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test2423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2423");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2424");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass10 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2425");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1L + "'", long5 == 1L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2426");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration6);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration6);
        java.lang.Class<?> wildcardClass10 = duration6.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2427");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) 97);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.lang.Class<?> wildcardClass4 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 97000L + "'", long3 == 97000L);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test2428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2428");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2429");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test2430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2430");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2431");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(duration9);
    }

    @Test
    public void test2432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2432");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 1000L + "'", long5 == 1000L);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 1000L + "'", long7 == 1000L);
    }

    @Test
    public void test2433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2433");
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
        long long15 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration14);
        boolean boolean16 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration14);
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
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 10000L + "'", long15 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test2434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2434");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000 + "'", int3 == 10000);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2435");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 10000000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.lang.Class<?> wildcardClass6 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10000000 + "'", int3 == 10000000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000000 + "'", int5 == 10000000);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2436");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration6);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration6);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2437");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        java.lang.Class<?> wildcardClass8 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2438");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2439");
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
        long long13 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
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
    }

    @Test
    public void test2440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2440");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2441");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test2442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2442");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
    }

    @Test
    public void test2443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2443");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 'a');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration4);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration4);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97000 + "'", int7 == 97000);
    }

    @Test
    public void test2444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2444");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration7);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration7);
        boolean boolean13 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration7);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 10000L + "'", long12 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test2445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2445");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(duration10);
    }

    @Test
    public void test2446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2446");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(duration8);
    }

    @Test
    public void test2447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2447");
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
        boolean boolean12 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass13 = duration3.getClass();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2448");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass8 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2449");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 32);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32000 + "'", int4 == 32000);
        org.junit.Assert.assertNotNull(duration5);
    }

    @Test
    public void test2450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2450");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        java.lang.Class<?> wildcardClass7 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 10000L + "'", long6 == 10000L);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test2451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2451");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 52000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2452");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 100000000000L);
        org.junit.Assert.assertNotNull(duration2);
    }

    @Test
    public void test2453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2453");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (-1));
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1000L) + "'", long3 == (-1000L));
    }

    @Test
    public void test2454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2454");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 1000L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 1000L + "'", long4 == 1000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2455");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) 0);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test2456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2456");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        java.time.Duration duration11 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration5);
        long long12 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration11);
        java.lang.Class<?> wildcardClass13 = duration11.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2457");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 'a');
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.lang.Class<?> wildcardClass6 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 97L + "'", long4 == 97L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2458");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.lang.Class<?> wildcardClass11 = duration3.getClass();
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
    public void test2459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2459");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10000L + "'", long4 == 10000L);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10000 + "'", int10 == 10000);
    }

    @Test
    public void test2460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2460");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (-1));
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
    }

    @Test
    public void test2461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2461");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 100L + "'", long6 == 100L);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2462");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 10L + "'", long3 == 10L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2463");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 1000);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration8);
        java.lang.Class<?> wildcardClass10 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test2464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2464");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 0);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2465");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long6 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + (-1L) + "'", long6 == (-1L));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + (-1L) + "'", long8 == (-1L));
    }

    @Test
    public void test2466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2466");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test2467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2467");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 10000000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
    }

    @Test
    public void test2468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2468");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2469");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2470");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 0L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test2471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2471");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (byte) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        boolean boolean8 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2472");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration9);
        long long11 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration9);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 10000L + "'", long11 == 10000L);
    }

    @Test
    public void test2473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2473");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) -1);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2474");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) -1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + (-1L) + "'", long3 == (-1L));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test2475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2475");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass11 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2476");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration12 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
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
    }

    @Test
    public void test2477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2477");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 35L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration8);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int11 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration10);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35000 + "'", int9 == 35000);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test2478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2478");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int9 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        boolean boolean11 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10000 + "'", int9 == 10000);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test2479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2479");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) (byte) -1);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.lang.Class<?> wildcardClass9 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2480");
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
        int int16 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration15);
        java.lang.Class<?> wildcardClass17 = duration15.getClass();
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test2481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2481");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 0);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration8);
        int int10 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration9);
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
    public void test2482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2482");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) 35);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2483");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        long long4 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 10L + "'", long4 == 10L);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test2484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2484");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", 10L);
        boolean boolean3 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.lang.Class<?> wildcardClass5 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test2485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2485");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1000 + "'", int5 == 1000);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1000 + "'", int7 == 1000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2486");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", 1L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        boolean boolean5 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1000 + "'", int3 == 1000);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2487");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration5);
        int int8 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        java.lang.Class<?> wildcardClass9 = duration5.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10000 + "'", int8 == 10000);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test2488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2488");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        boolean boolean7 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        java.lang.Class<?> wildcardClass8 = duration3.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test2489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2489");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", (long) (byte) 0);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test2490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2490");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 52000);
        java.lang.Class<?> wildcardClass3 = duration2.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test2491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2491");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test2492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2492");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) (byte) 1);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 1000L + "'", long3 == 1000L);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1000 + "'", int4 == 1000);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2493");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("", 0L);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        int int4 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration2);
        java.time.Duration duration5 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration5);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration5);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration5);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(duration5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
    }

    @Test
    public void test2494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2494");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getMillis("hi!", (long) 100);
        long long3 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        long long7 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        long long8 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration4);
        int int9 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration4);
        java.time.Duration duration10 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration4);
        java.lang.Class<?> wildcardClass11 = duration4.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 100L + "'", long3 == 100L);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 100L + "'", long5 == 100L);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 100L + "'", long7 == 100L);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 100L + "'", long8 == 100L);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(duration10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2495");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration7);
        java.time.Duration duration9 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration7);
        int int10 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration9);
        java.lang.Class<?> wildcardClass11 = duration9.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10000 + "'", int6 == 10000);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(duration9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test2496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2496");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        java.time.Duration duration6 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration7 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration3);
        long long9 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration8);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(duration6);
        org.junit.Assert.assertNotNull(duration7);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 10000L + "'", long9 == 10000L);
    }

    @Test
    public void test2497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2497");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", 97000L);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test2498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2498");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration3);
        int int5 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int6 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration3);
        int int7 = org.apache.commons.lang3.time.DurationUtils.toMillisInt(duration3);
        int int8 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration3);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10000 + "'", int5 == 10000);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10000 + "'", int7 == 10000);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test2499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2499");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("", (long) 1000);
        java.time.Duration duration3 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        boolean boolean4 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int5 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertNotNull(duration3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test2500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DurationUtilsRandoopTest4.test2500");
        java.time.Duration duration2 = org.apache.commons.lang3.time.DurationUtils.getSeconds("hi!", (long) (short) 10);
        int int3 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMilli(duration2);
        java.time.Duration duration4 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        long long5 = org.apache.commons.lang3.time.DurationUtils.toMillisLong(duration2);
        boolean boolean6 = org.apache.commons.lang3.time.DurationUtils.isPositive(duration2);
        int int7 = org.apache.commons.lang3.time.DurationUtils.getNanosOfMiili(duration2);
        java.time.Duration duration8 = org.apache.commons.lang3.time.DurationUtils.zeroIfNull(duration2);
        java.lang.Class<?> wildcardClass9 = duration8.getClass();
        org.junit.Assert.assertNotNull(duration2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(duration4);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 10000L + "'", long5 == 10000L);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(duration8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }
}

