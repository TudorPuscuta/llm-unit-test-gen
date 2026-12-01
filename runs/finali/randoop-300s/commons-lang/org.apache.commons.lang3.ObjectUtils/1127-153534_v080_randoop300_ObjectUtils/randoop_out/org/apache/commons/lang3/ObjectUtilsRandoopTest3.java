package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ObjectUtilsRandoopTest3 {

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
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1501");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray7 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(serializableSupplierArray3, "");
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray7);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray7, new java.util.function.Supplier[] { null });
    }

    @Test
    public void test1502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1502");
        java.util.stream.IntStream intStream0 = null;
        java.util.stream.IntStream[] intStreamArray1 = new java.util.stream.IntStream[] { intStream0 };
        java.util.stream.IntStream intStream2 = org.apache.commons.lang3.ObjectUtils.firstNonNull(intStreamArray1);
        org.junit.Assert.assertNotNull(intStreamArray1);
        org.junit.Assert.assertArrayEquals(intStreamArray1, new java.util.stream.IntStream[] { null });
        org.junit.Assert.assertNull(intStream2);
    }

    @Test
    public void test1503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1503");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!", "hi!", "", "hi!", "" };
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.median(strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!", "hi!", "", "hi!", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1504");
        java.lang.String[] strArray2 = new java.lang.String[] { "hi!", "hi!" };
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.min(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test1505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1505");
        java.lang.Object[] objArray4 = new java.lang.Object[] { '4', (byte) 1, 100, (byte) 100 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[4, 1, 100, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[4, 1, 100, 100]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1506");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 100.0d);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100.0" + "'", str1, "100.0");
    }

    @Test
    public void test1507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1507");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.StringBuffer>[] stringBufferSupplierArray2 = (java.util.function.Supplier<java.lang.StringBuffer>[]) supplierArray1;
        java.lang.StringBuffer stringBuffer3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(stringBufferSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(stringBufferSupplierArray2);
        org.junit.Assert.assertArrayEquals(stringBufferSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(stringBuffer3);
    }

    @Test
    public void test1508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1508");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder1 = org.apache.commons.lang3.ObjectUtils.clone(strBuilder0);
        org.junit.Assert.assertNull(strBuilder1);
    }

    @Test
    public void test1509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1509");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (short) 100);
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 100L + "'", long1 == 100L);
    }

    @Test
    public void test1510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1510");
        java.lang.AutoCloseable autoCloseable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.AutoCloseable autoCloseable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(autoCloseable0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1511");
        java.lang.Class<?> wildcardClass0 = null;
        java.lang.Class[] classArray2 = new java.lang.Class[1];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray3 = (java.lang.Class<?>[]) classArray2;
        wildcardClassArray3[0] = wildcardClass0;
        java.lang.Class<?> wildcardClass6 = org.apache.commons.lang3.ObjectUtils.firstNonNull(wildcardClassArray3);
        org.junit.Assert.assertNotNull(classArray2);
        org.junit.Assert.assertArrayEquals(classArray2, new java.lang.Class[] { null });
        org.junit.Assert.assertNotNull(wildcardClassArray3);
        org.junit.Assert.assertArrayEquals(wildcardClassArray3, new java.lang.Class[] { null });
        org.junit.Assert.assertNull(wildcardClass6);
    }

    @Test
    public void test1512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1512");
        java.lang.String[] strArray3 = new java.lang.String[] { "", "hi!", "" };
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.min(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "hi!", "" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test1513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1513");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (-1.0d), duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1514");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (short) -1);
// flaky "1) test1514(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6ba487a" + "'", str1, "6ba487a");
    }

    @Test
    public void test1515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1515");
        java.lang.constant.Constable constable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.constant.Constable) (-1L));
        org.junit.Assert.assertEquals("'" + constable1 + "' != '" + (-1L) + "'", constable1, (-1L));
    }

    @Test
    public void test1516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1516");
        java.lang.constant.ConstantDesc constantDesc0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.constant.ConstantDesc constantDesc1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(constantDesc0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1517");
        java.io.Flushable flushable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.io.Flushable flushable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(flushable0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1518");
        java.lang.Comparable<java.lang.String> strComparable1 = org.apache.commons.lang3.ObjectUtils.clone((java.lang.Comparable<java.lang.String>) "");
        org.junit.Assert.assertNull(strComparable1);
    }

    @Test
    public void test1519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1519");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((-1));
    }

    @Test
    public void test1520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1520");
        java.lang.Object[] objArray5 = new java.lang.Object[] { '#', 10, 1, 100L, 0L };
        int int6 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[#, 10, 1, 100, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[#, 10, 1, 100, 0]");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 61254357 + "'", int6 == 61254357);
    }

    @Test
    public void test1521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1521");
        java.lang.String[] strArray4 = new java.lang.String[] { "hi!", "hi!", "", "hi!" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test1522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1522");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 100.0d, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1523");
        java.io.Closeable closeable0 = null;
        java.io.Closeable closeable1 = org.apache.commons.lang3.ObjectUtils.CONST(closeable0);
        org.junit.Assert.assertNull(closeable1);
    }

    @Test
    public void test1524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1524");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1525");
        java.lang.Object[] objArray4 = new java.lang.Object[] { true, (byte) 100, 1.0f, 1 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[true, 100, 1.0, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[true, 100, 1.0, 1]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1526");
        java.lang.Object[] objArray2 = new java.lang.Object[] { '#', '4' };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[#, 4]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[#, 4]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1527");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) 0, 10L, (short) 1, '#', true, 100 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[0, 10, 1, #, true, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[0, 10, 1, #, true, 100]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1528");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (short) 100 };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[100]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1529");
        java.util.function.Supplier<java.lang.Cloneable> cloneableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.Cloneable>[] cloneableSupplierArray3 = (java.util.function.Supplier<java.lang.Cloneable>[]) supplierArray2;
        cloneableSupplierArray3[0] = cloneableSupplier0;
        java.lang.Cloneable cloneable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(cloneableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(cloneableSupplierArray3);
        org.junit.Assert.assertArrayEquals(cloneableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(cloneable6);
    }

    @Test
    public void test1530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1530");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 100.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1531");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 10.0f, 10L, 0.0d };
        int int4 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10.0, 10, 0.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10.0, 10, 0.0]");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2032170389 + "'", int4 == 2032170389);
    }

    @Test
    public void test1532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1532");
        java.io.Flushable flushable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.io.Flushable flushable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(flushable0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1533");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) 100L);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "64" + "'", str1, "64");
    }

    @Test
    public void test1534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1534");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (byte) 0, (java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1535");
        java.lang.Object obj2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.lang.Object) 1, (java.lang.Object) (short) 0);
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + 1 + "'", obj2, 1);
    }

    @Test
    public void test1536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1536");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.Cloneable>[] cloneableSupplierArray2 = (java.util.function.Supplier<java.lang.Cloneable>[]) supplierArray1;
        java.lang.Cloneable cloneable3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(cloneableSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(cloneableSupplierArray2);
        org.junit.Assert.assertArrayEquals(cloneableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(cloneable3);
    }

    @Test
    public void test1537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1537");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (-1), "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1" + "'", str2, "-1");
    }

    @Test
    public void test1538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1538");
        java.lang.Object obj0 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(obj0, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1539");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 'a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1540");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        org.apache.commons.lang3.ObjectUtils.Null null1 = null;
        org.apache.commons.lang3.ObjectUtils.Null null2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(null0, null1);
        org.junit.Assert.assertNull(null2);
    }

    @Test
    public void test1541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1541");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!", "", "hi!", "hi!", "", "hi!" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.median(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!", "", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test1542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1542");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (-1));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1543");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1544");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 100L);
// flaky "2) test1544(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1fee34f3" + "'", str1, "1fee34f3");
    }

    @Test
    public void test1545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1545");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (byte) 10);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 10 + "'", byte1 == (byte) 10);
    }

    @Test
    public void test1546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1546");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils objectUtils2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtils0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1547");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 0L, (java.lang.Object) 0L);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1548");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.StringBuilder[]>[] stringBuilderArraySupplierArray2 = (java.util.function.Supplier<java.lang.StringBuilder[]>[]) supplierArray1;
        java.lang.StringBuilder[] stringBuilderArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<java.lang.StringBuilder[]>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(stringBuilderArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(stringBuilderArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(stringBuilderArray3);
    }

    @Test
    public void test1549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1549");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 1.0f, (short) 100, (-1.0f) };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[1.0, 100, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[1.0, 100, -1.0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1550");
        java.lang.String[] strArray2 = new java.lang.String[] { "hi!", "" };
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.max(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test1551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1551");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1552");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 10.0d, (java.lang.Object) '4');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1553");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Flushable>[] flushableSupplierArray2 = (java.util.function.Supplier<java.io.Flushable>[]) supplierArray1;
        java.io.Flushable flushable3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(flushableSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(flushableSupplierArray2);
        org.junit.Assert.assertArrayEquals(flushableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(flushable3);
    }

    @Test
    public void test1554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1554");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 0L);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 0.0d + "'", double1 == 0.0d);
    }

    @Test
    public void test1555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1555");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 1, 1.0d, 'a', 0, (-1.0d) };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[1, 1.0, a, 0, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[1, 1.0, a, 0, -1.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1556");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (-1.0d), 100.0f, '#' };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[-1.0, 100.0, #]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[-1.0, 100.0, #]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1557");
        java.lang.String[] strArray2 = new java.lang.String[] { "", "" };
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.max(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1558");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 0L);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 0.0f + "'", float1 == 0.0f);
    }

    @Test
    public void test1559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1559");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (-1.0f), 0.0d, 100L };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[-1.0, 0.0, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[-1.0, 0.0, 100]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1560");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1561");
        java.lang.Cloneable cloneable0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(cloneable0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1562");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) false, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false" + "'", str2, "false");
    }

    @Test
    public void test1563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1563");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray1 = new java.lang.reflect.GenericDeclaration[] { genericDeclaration0 };
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(genericDeclarationArray1);
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[] { null });
        org.junit.Assert.assertNotNull(genericDeclarationArray2);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray2, new java.lang.reflect.GenericDeclaration[] { null });
    }

    @Test
    public void test1564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1564");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField1 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField2 = org.apache.commons.lang3.ObjectUtils.getIfNull(wildcardClassOfField0, wildcardClassOfField1);
        org.junit.Assert.assertNull(wildcardClassOfField2);
    }

    @Test
    public void test1565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1565");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder(10);
    }

    @Test
    public void test1566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1566");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.Readable>[] readableSupplierArray2 = (java.util.function.Supplier<java.lang.Readable>[]) supplierArray1;
        java.lang.Readable readable3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<java.lang.Readable>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(readableSupplierArray2);
        org.junit.Assert.assertArrayEquals(readableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(readable3);
    }

    @Test
    public void test1567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1567");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (-1.0f));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "bf800000" + "'", str1, "bf800000");
    }

    @Test
    public void test1568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1568");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (-1.0f));
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + (-1.0d) + "'", double1 == (-1.0d));
    }

    @Test
    public void test1569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1569");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Appendable appendable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(appendable0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1570");
        int int3 = org.apache.commons.lang3.ObjectUtils.compare("hi!", "hi!", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1571");
        java.lang.reflect.Type type0 = null;
        java.lang.reflect.Type type1 = org.apache.commons.lang3.ObjectUtils.clone(type0);
        org.junit.Assert.assertNull(type1);
    }

    @Test
    public void test1572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1572");
        char[] charArray5 = new char[] { '4', ' ', '#', 'a', ' ' };
        java.util.function.Supplier<java.lang.String> strSupplier6 = null;
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.toString(charArray5, strSupplier6);
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#', 'a', ' ' });
    }

    @Test
    public void test1573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1573");
        java.lang.reflect.AnnotatedElement[] annotatedElementArray0 = new java.lang.reflect.AnnotatedElement[] {};
        java.lang.reflect.AnnotatedElement annotatedElement1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(annotatedElementArray0);
        org.junit.Assert.assertNotNull(annotatedElementArray0);
        org.junit.Assert.assertArrayEquals(annotatedElementArray0, new java.lang.reflect.AnnotatedElement[] {});
        org.junit.Assert.assertNull(annotatedElement1);
    }

    @Test
    public void test1574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1574");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1575");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(null0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1576");
        java.io.Writer[] writerArray0 = null;
        java.io.Writer writer1 = org.apache.commons.lang3.ObjectUtils.mode(writerArray0);
        org.junit.Assert.assertNull(writer1);
    }

    @Test
    public void test1577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1577");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) 'a');
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 97 + "'", short1 == (short) 97);
    }

    @Test
    public void test1578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1578");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.reflect.GenericDeclaration genericDeclaration1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(genericDeclaration0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1579");
        java.lang.Object[] objArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1580");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) '4', duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1581");
        java.lang.Object obj1 = null;
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 1, obj1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1582");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (short) 10);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 10 + "'", byte1 == (byte) 10);
    }

    @Test
    public void test1583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1583");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 0L, (-1), '#', '#', 10, 100 };
        int int7 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[0, -1, #, #, 10, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[0, -1, #, #, 10, 100]");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 887656890 + "'", int7 == 887656890);
    }

    @Test
    public void test1584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1584");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 10, 'a', true };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10, a, true]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10, a, true]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1585");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1586");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier6 = null;
        java.util.function.Supplier[] supplierArray8 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray9 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray8;
        serializableSupplierArray9[0] = serializableSupplier6;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray12 = org.apache.commons.lang3.ObjectUtils.getIfNull(serializableSupplierArray3, serializableSupplierArray9);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray8);
        org.junit.Assert.assertArrayEquals(supplierArray8, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray9);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray9, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray12);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray12, new java.util.function.Supplier[] { null });
    }

    @Test
    public void test1587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1587");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<org.apache.commons.lang3.ObjectUtils>[] objectUtilsSupplierArray2 = (java.util.function.Supplier<org.apache.commons.lang3.ObjectUtils>[]) supplierArray1;
        org.apache.commons.lang3.ObjectUtils objectUtils3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<org.apache.commons.lang3.ObjectUtils>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(objectUtilsSupplierArray2);
        org.junit.Assert.assertArrayEquals(objectUtilsSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(objectUtils3);
    }

    @Test
    public void test1588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1588");
        java.lang.constant.Constable constable1 = org.apache.commons.lang3.ObjectUtils.CONST((java.lang.constant.Constable) '#');
        org.junit.Assert.assertEquals("'" + constable1 + "' != '" + '#' + "'", constable1, '#');
    }

    @Test
    public void test1589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1589");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 0.0f, 0.0d, (-1) };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0.0, 0.0, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0.0, 0.0, -1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1590");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (byte) -1, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1591");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (byte) 10, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1592");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 10L, 100, 100.0f, "hi!" };
        int int5 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[10, 100, 100.0, hi!]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[10, 100, 100.0, hi!]");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 374189531 + "'", int5 == 374189531);
    }

    @Test
    public void test1593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1593");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 'a', duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1594");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray0 = new java.lang.reflect.GenericDeclaration[] {};
        java.lang.reflect.GenericDeclaration genericDeclaration1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(genericDeclarationArray0);
        org.junit.Assert.assertNotNull(genericDeclarationArray0);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray0, new java.lang.reflect.GenericDeclaration[] {});
        org.junit.Assert.assertNull(genericDeclaration1);
    }

    @Test
    public void test1595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1595");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 100.0f);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1596");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1597");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(100);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 100 + "'", int1 == 100);
    }

    @Test
    public void test1598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1598");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 10L);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10" + "'", str1, "10");
    }

    @Test
    public void test1599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1599");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) '4');
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 52L + "'", long1 == 52L);
    }

    @Test
    public void test1600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1600");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (-1));
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + (-1L) + "'", long1 == (-1L));
    }

    @Test
    public void test1601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1601");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) (short) 1);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1 + "'", int1 == 1);
    }

    @Test
    public void test1602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1602");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 0 };
        int int2 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[0]");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 31 + "'", int2 == 31);
    }

    @Test
    public void test1603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1603");
        java.lang.constant.ConstantDesc constantDesc1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.constant.ConstantDesc) 1.0f);
        org.junit.Assert.assertEquals("'" + constantDesc1 + "' != '" + 1.0f + "'", constantDesc1, 1.0f);
    }

    @Test
    public void test1604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1604");
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray0 = null;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray1 = org.apache.commons.lang3.ObjectUtils.CONST(serializableSupplierArray0);
        org.junit.Assert.assertNull(serializableSupplierArray1);
    }

    @Test
    public void test1605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1605");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 1L, (java.lang.Object) '#');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1606");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strBuilder0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1607");
        java.lang.Object[] objArray6 = new java.lang.Object[] { '4', (byte) 1, (short) 1, "hi!", 10.0d, 1L };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[4, 1, 1, hi!, 10.0, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[4, 1, 1, hi!, 10.0, 1]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1608");
        java.lang.Object[] objArray3 = new java.lang.Object[] { ' ', 'a', (byte) 1 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[ , a, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[ , a, 1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1609");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((-1.0d));
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + (-1.0d) + "'", double1 == (-1.0d));
    }

    @Test
    public void test1610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1610");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1611");
        java.util.function.Supplier<java.lang.AutoCloseable> autoCloseableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.AutoCloseable>[] autoCloseableSupplierArray3 = (java.util.function.Supplier<java.lang.AutoCloseable>[]) supplierArray2;
        autoCloseableSupplierArray3[0] = autoCloseableSupplier0;
        java.lang.AutoCloseable autoCloseable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(autoCloseableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(autoCloseableSupplierArray3);
        org.junit.Assert.assertArrayEquals(autoCloseableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(autoCloseable6);
    }

    @Test
    public void test1612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1612");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) true, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "true" + "'", str2, "true");
    }

    @Test
    public void test1613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1613");
        java.lang.StringBuilder[] stringBuilderArray0 = new java.lang.StringBuilder[] {};
        java.lang.StringBuilder[] stringBuilderArray1 = org.apache.commons.lang3.ObjectUtils.CONST(stringBuilderArray0);
        org.junit.Assert.assertNotNull(stringBuilderArray0);
        org.junit.Assert.assertArrayEquals(stringBuilderArray0, new java.lang.StringBuilder[] {});
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] {});
    }

    @Test
    public void test1614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1614");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 0L);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1615");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (short) 10, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1616");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 100.0f);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 100.0d + "'", double1 == 100.0d);
    }

    @Test
    public void test1617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1617");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 10, 10.0f, (-1L), (byte) 0, 10.0d, (-1.0f) };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[10, 10.0, -1, 0, 10.0, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[10, 10.0, -1, 0, 10.0, -1.0]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1618");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (short) 0);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 0.0f + "'", float1 == 0.0f);
    }

    @Test
    public void test1619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1619");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) '#', (java.lang.Object) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1620");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (-1L) };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[-1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[-1]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1621");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 1.0d };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[1.0]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1622");
        char[] charArray6 = new char[] { ' ', '#', '4', 'a', '#', ' ' };
        char[] charArray7 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '#', '4', 'a', '#', ' ' });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { ' ', '#', '4', 'a', '#', ' ' });
    }

    @Test
    public void test1623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1623");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (-1));
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + (-1.0f) + "'", float1 == (-1.0f));
    }

    @Test
    public void test1624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1624");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        org.apache.commons.lang3.ObjectUtils.Null null1 = null;
        org.apache.commons.lang3.ObjectUtils.Null null2 = org.apache.commons.lang3.ObjectUtils.getIfNull(null0, null1);
        org.junit.Assert.assertNull(null2);
    }

    @Test
    public void test1625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1625");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (short) 100);
// flaky "3) test1625(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a951c52" + "'", str1, "a951c52");
    }

    @Test
    public void test1626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1626");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1627");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 100.0d, (byte) -1, (byte) -1 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100.0, -1, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100.0, -1, -1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1628");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (-1.0f));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1629");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) '4');
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 52 + "'", byte1 == (byte) 52);
    }

    @Test
    public void test1630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1630");
        java.lang.StringBuilder[] stringBuilderArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuilder stringBuilder1 = org.apache.commons.lang3.ObjectUtils.median(stringBuilderArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The validated array is empty");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1631");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1632");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) "");
    }

    @Test
    public void test1633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1633");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!", "", "hi!", "hi!", "hi!", "" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.min(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!", "", "hi!", "hi!", "hi!", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test1634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1634");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (short) -1);
    }

    @Test
    public void test1635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1635");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1636");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) true);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1637");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (short) 10);
    }

    @Test
    public void test1638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1638");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(intBaseStream0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1639");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) 0, 10.0d, 10, (short) 10, (-1), (byte) 10 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[0, 10.0, 10, 10, -1, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[0, 10.0, 10, 10, -1, 10]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1640");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 100.0f, 0, 0.0d };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100.0, 0, 0.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100.0, 0, 0.0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1641");
        java.lang.Object obj1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible((java.lang.Object) (byte) -1);
        org.junit.Assert.assertEquals("'" + obj1 + "' != '" + (byte) -1 + "'", obj1, (byte) -1);
    }

    @Test
    public void test1642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1642");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (byte) 0);
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 0L + "'", long1 == 0L);
    }

    @Test
    public void test1643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1643");
        java.util.function.Supplier<java.lang.Appendable> appendableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.Appendable>[] appendableSupplierArray3 = (java.util.function.Supplier<java.lang.Appendable>[]) supplierArray2;
        appendableSupplierArray3[0] = appendableSupplier0;
        java.lang.Appendable appendable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(appendableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(appendableSupplierArray3);
        org.junit.Assert.assertArrayEquals(appendableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(appendable6);
    }

    @Test
    public void test1644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1644");
        java.lang.Object[] objArray5 = new java.lang.Object[] { (byte) 0, (-1.0f), (short) 10, 'a', 100.0d };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[0, -1.0, 10, a, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[0, -1.0, 10, a, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1645");
        java.io.Closeable[] closeableArray0 = new java.io.Closeable[] {};
        java.io.Closeable closeable1 = null;
        java.io.Closeable[] closeableArray2 = new java.io.Closeable[] { closeable1 };
        java.io.Closeable[] closeableArray3 = org.apache.commons.lang3.ObjectUtils.getIfNull(closeableArray0, closeableArray2);
        org.junit.Assert.assertNotNull(closeableArray0);
        org.junit.Assert.assertArrayEquals(closeableArray0, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertArrayEquals(closeableArray2, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray3);
        org.junit.Assert.assertArrayEquals(closeableArray3, new java.io.Closeable[] {});
    }

    @Test
    public void test1646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1646");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) -1, (byte) 100, 'a', 1.0d, ' ', (short) 10 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[-1, 100, a, 1.0,  , 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[-1, 100, a, 1.0,  , 10]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1647");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) 'a');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "61" + "'", str1, "61");
    }

    @Test
    public void test1648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1648");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1649");
        char[] charArray4 = new char[] { '4', '#', ' ', ' ' };
        char[] charArray9 = new char[] { '4', '#', ' ', ' ' };
        char[] charArray14 = new char[] { '4', '#', ' ', ' ' };
        char[] charArray19 = new char[] { '4', '#', ' ', ' ' };
        char[][] charArray20 = new char[][] { charArray4, charArray9, charArray14, charArray19 };
        char[][] charArray21 = org.apache.commons.lang3.ObjectUtils.CONST(charArray20);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '4', '#', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '4', '#', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { '4', '#', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] { '4', '#', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertNotNull(charArray21);
    }

    @Test
    public void test1650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1650");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 0.0d, 10.0d, (short) 100, "hi!", 1.0f };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[0.0, 10.0, 100, hi!, 1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[0.0, 10.0, 100, hi!, 1.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1651");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1652");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder(100);
    }

    @Test
    public void test1653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1653");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (byte) 10, 10L, (-1), 100.0d, 0L, ' ' };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[10, 10, -1, 100.0, 0,  ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[10, 10, -1, 100.0, 0,  ]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1654");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (byte) -1);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + (-1.0d) + "'", double1 == (-1.0d));
    }

    @Test
    public void test1655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1655");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 100 };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[100]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1656");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1657");
        java.lang.AutoCloseable autoCloseable0 = null;
        java.lang.AutoCloseable autoCloseable1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(autoCloseable0);
        org.junit.Assert.assertNull(autoCloseable1);
    }

    @Test
    public void test1658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1658");
        java.lang.String[] strArray3 = new java.lang.String[] { "", "hi!", "hi!" };
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.max(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test1659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1659");
        java.io.Closeable closeable0 = null;
        java.io.Closeable closeable1 = null;
        java.io.Closeable closeable2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(closeable0, closeable1);
        org.junit.Assert.assertNull(closeable2);
    }

    @Test
    public void test1660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1660");
        java.lang.constant.ConstantDesc constantDesc1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.constant.ConstantDesc) 0.0f);
        org.junit.Assert.assertEquals("'" + constantDesc1 + "' != '" + 0.0f + "'", constantDesc1, 0.0f);
    }

    @Test
    public void test1661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1661");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1662");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<org.apache.commons.lang3.ObjectUtils.Null>[] nullSupplierArray2 = (java.util.function.Supplier<org.apache.commons.lang3.ObjectUtils.Null>[]) supplierArray1;
        org.apache.commons.lang3.ObjectUtils.Null null3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(nullSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(nullSupplierArray2);
        org.junit.Assert.assertArrayEquals(nullSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(null3);
    }

    @Test
    public void test1663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1663");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST(1.0f);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 1.0f + "'", float1 == 1.0f);
    }

    @Test
    public void test1664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1664");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 1, (byte) 1, (-1) };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[1, 1, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[1, 1, -1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1665");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 0.0f);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 0.0d + "'", double1 == 0.0d);
    }

    @Test
    public void test1666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1666");
        java.io.Closeable closeable0 = null;
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] { closeable0 };
        java.io.Closeable[] closeableArray2 = org.apache.commons.lang3.ObjectUtils.CONST(closeableArray1);
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertArrayEquals(closeableArray2, new java.io.Closeable[] { null });
    }

    @Test
    public void test1667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1667");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) "hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1668");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) '#');
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 35 + "'", short1 == (short) 35);
    }

    @Test
    public void test1669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1669");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) '#');
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 35L + "'", long1 == 35L);
    }

    @Test
    public void test1670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1670");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1671");
        char[] charArray3 = new char[] { '4', ' ', 'a' };
        char[] charArray7 = new char[] { '4', ' ', 'a' };
        char[][] charArray8 = new char[][] { charArray3, charArray7 };
        char[] charArray12 = new char[] { '4', ' ', 'a' };
        char[] charArray16 = new char[] { '4', ' ', 'a' };
        char[][] charArray17 = new char[][] { charArray12, charArray16 };
        char[] charArray21 = new char[] { '4', ' ', 'a' };
        char[] charArray25 = new char[] { '4', ' ', 'a' };
        char[][] charArray26 = new char[][] { charArray21, charArray25 };
        char[][][] charArray27 = new char[][][] { charArray8, charArray17, charArray26 };
        char[][] charArray28 = org.apache.commons.lang3.ObjectUtils.mode(charArray27);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '4', ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertNotNull(charArray27);
        org.junit.Assert.assertNull(charArray28);
    }

    @Test
    public void test1672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1672");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (byte) 100, '4', (short) 0 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100, 4, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100, 4, 0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1673");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField1 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(wildcardClassOfField0, wildcardClassOfField1);
        org.junit.Assert.assertNull(wildcardClassOfField2);
    }

    @Test
    public void test1674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1674");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 1.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1675");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream1 = org.apache.commons.lang3.ObjectUtils.CONST(intBaseStream0);
        org.junit.Assert.assertNull(intBaseStream1);
    }

    @Test
    public void test1676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1676");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0.0d, (java.lang.Object) 1L);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1677");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 1.0d, (java.lang.Object) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1678");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 100.0d, (java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1679");
        char[][] charArray0 = new char[][] {};
        // The following exception was thrown during execution in test generation
        try {
            char[][] charArray1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(charArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: object");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[][] {});
    }

    @Test
    public void test1680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1680");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 10.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1681");
        java.lang.String[] strArray6 = new java.lang.String[] { "", "", "hi!", "hi!", "hi!", "hi!" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.max(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "", "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test1682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1682");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1683");
        java.lang.Appendable appendable0 = null;
        java.lang.Appendable appendable1 = null;
        java.lang.Appendable appendable2 = org.apache.commons.lang3.ObjectUtils.getIfNull(appendable0, appendable1);
        org.junit.Assert.assertNull(appendable2);
    }

    @Test
    public void test1684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1684");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) "");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1685");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 10L);
// flaky "4) test1685(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "369ba682" + "'", str1, "369ba682");
    }

    @Test
    public void test1686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1686");
        java.io.Reader reader0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(reader0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1687");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 10L, 1.0d, (byte) 1, (short) 10, 'a', (byte) 10 };
        int int7 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[10, 1.0, 1, 10, a, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[10, 1.0, 1, 10, a, 10]");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 233264937 + "'", int7 == 233264937);
    }

    @Test
    public void test1688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1688");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (-1.0f), duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1689");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1690");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1691");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) ' ');
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 32 + "'", short1 == (short) 32);
    }

    @Test
    public void test1692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1692");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 10L);
    }

    @Test
    public void test1693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1693");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (short) 0, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test1694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1694");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (short) 1);
    }

    @Test
    public void test1695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1695");
        java.lang.Object[] objArray0 = new java.lang.Object[] {};
        int int1 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray0);
        org.junit.Assert.assertNotNull(objArray0);
        org.junit.Assert.assertArrayEquals(objArray0, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1 + "'", int1 == 1);
    }

    @Test
    public void test1696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1696");
        java.lang.Object[] objArray4 = new java.lang.Object[] { (byte) 0, 10.0f, (-1.0f), 'a' };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[0, 10.0, -1.0, a]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[0, 10.0, -1.0, a]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1697");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.Class<java.lang.reflect.GenericDeclaration> genericDeclarationClass1 = org.apache.commons.lang3.ObjectUtils.getClass(genericDeclaration0);
        org.junit.Assert.assertNull(genericDeclarationClass1);
    }

    @Test
    public void test1698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1698");
        java.util.Iterator<java.lang.String> strItor0 = null;
        java.util.Iterator<java.lang.String> strItor1 = org.apache.commons.lang3.ObjectUtils.CONST(strItor0);
        org.junit.Assert.assertNull(strItor1);
    }

    @Test
    public void test1699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1699");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1700");
        java.lang.reflect.Type[] typeArray0 = new java.lang.reflect.Type[] {};
        java.lang.reflect.Type type1 = org.apache.commons.lang3.ObjectUtils.mode(typeArray0);
        org.junit.Assert.assertNotNull(typeArray0);
        org.junit.Assert.assertArrayEquals(typeArray0, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNull(type1);
    }

    @Test
    public void test1701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1701");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) (byte) 100);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 100 + "'", short1 == (short) 100);
    }

    @Test
    public void test1702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1702");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (-1.0d) };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[-1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[-1.0]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1703");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 10L, true, (-1) };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10, true, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10, true, -1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1704");
        java.lang.Object[] objArray3 = new java.lang.Object[] { ' ', 0, 0.0d };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[ , 0, 0.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[ , 0, 0.0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1705");
        java.lang.Class<?> wildcardClass0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(wildcardClass0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1706");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (byte) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10" + "'", str1, "10");
    }

    @Test
    public void test1707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1707");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (-1), (java.lang.Object) 1L);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1708");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) ' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1709");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (byte) 1, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1" + "'", str2, "1");
    }

    @Test
    public void test1710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1710");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (short) -1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ffffffff" + "'", str1, "ffffffff");
    }

    @Test
    public void test1711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1711");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 10, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1712");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1713");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (-1L), (java.lang.Object) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1714");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) false);
// flaky "5) test1714(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "620af7f3" + "'", str1, "620af7f3");
    }

    @Test
    public void test1715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1715");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.Null null2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(null0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1716");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (-1L), 100.0f, 100L, (short) 100, 100.0d, (byte) 100 };
        int int7 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[-1, 100.0, 100, 100, 100.0, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[-1, 100.0, 100, 100, 100.0, 100]");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1633408987) + "'", int7 == (-1633408987));
    }

    @Test
    public void test1717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1717");
        java.lang.Object[] objArray5 = new java.lang.Object[] { ' ', false, (short) 1, 1L, (short) 100 };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[ , false, 1, 1, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[ , false, 1, 1, 100]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1718");
        java.util.function.Supplier<org.apache.commons.lang3.builder.Builder<java.lang.String>> strBuilderSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<org.apache.commons.lang3.builder.Builder<java.lang.String>>[] strBuilderSupplierArray3 = (java.util.function.Supplier<org.apache.commons.lang3.builder.Builder<java.lang.String>>[]) supplierArray2;
        strBuilderSupplierArray3[0] = strBuilderSupplier0;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(strBuilderSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(strBuilderSupplierArray3);
        org.junit.Assert.assertArrayEquals(strBuilderSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(strBuilder6);
    }

    @Test
    public void test1719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1719");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) "");
// flaky "6) test1719(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "80a4fc9" + "'", str1, "80a4fc9");
    }

    @Test
    public void test1720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1720");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(wildcardClassOfField0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1721");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 100.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1722");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (short) 10, (-1.0f), (-1L) };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10, -1.0, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10, -1.0, -1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1723");
        java.lang.String[] strArray4 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.max(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test1724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1724");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray1 = new java.lang.reflect.GenericDeclaration[] { genericDeclaration0 };
        java.lang.Class<java.lang.reflect.GenericDeclaration[]> genericDeclarationArrayClass2 = org.apache.commons.lang3.ObjectUtils.getClass(genericDeclarationArray1);
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[] { null });
        org.junit.Assert.assertNotNull(genericDeclarationArrayClass2);
    }

    @Test
    public void test1725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1725");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray17 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray23 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray29 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray35 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[][] strArray36 = new java.lang.String[][] { strArray5, strArray11, strArray17, strArray23, strArray29, strArray35 };
        java.lang.String[] strArray37 = org.apache.commons.lang3.ObjectUtils.firstNonNull(strArray36);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray36);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "hi!", "hi!", "hi!", "", "hi!" });
    }

    @Test
    public void test1726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1726");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 1.0d, (byte) 0, 0.0d, "", 10.0f };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[1.0, 0, 0.0, , 10.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[1.0, 0, 0.0, , 10.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1727");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils objectUtils1 = org.apache.commons.lang3.ObjectUtils.clone(objectUtils0);
        org.junit.Assert.assertNull(objectUtils1);
    }

    @Test
    public void test1728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1728");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) (short) -1);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) -1 + "'", short1 == (short) -1);
    }

    @Test
    public void test1729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1729");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (-1));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1730");
        java.lang.reflect.AnnotatedElement annotatedElement0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.reflect.AnnotatedElement annotatedElement1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(annotatedElement0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1731");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 100.0f, 10 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[100.0, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[100.0, 10]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1732");
        java.lang.Object[] objArray1 = new java.lang.Object[] { '#' };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[#]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[#]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1733");
        java.lang.Object[] objArray3 = new java.lang.Object[] { '#', (short) 0, 10L };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[#, 0, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[#, 0, 10]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1734");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) true);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "true" + "'", str1, "true");
    }

    @Test
    public void test1735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1735");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 100L, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100" + "'", str2, "100");
    }

    @Test
    public void test1736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1736");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1737");
        java.lang.StringBuffer[] stringBufferArray0 = null;
        java.lang.StringBuffer stringBuffer1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBufferArray0);
        org.junit.Assert.assertNull(stringBuffer1);
    }

    @Test
    public void test1738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1738");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) 1L);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1" + "'", str1, "1");
    }

    @Test
    public void test1739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1739");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (-1.0d));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0" + "'", str1, "-1.0");
    }

    @Test
    public void test1740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1740");
        java.lang.Object[] objArray4 = new java.lang.Object[] { "", 0, (byte) 1, (byte) 10 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[, 0, 1, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[, 0, 1, 10]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1741");
        java.lang.Object[] objArray2 = new java.lang.Object[] { ' ', (-1.0d) };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[ , -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[ , -1.0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1742");
        java.util.ListIterator[] listIteratorArray1 = new java.util.ListIterator[0];
        @SuppressWarnings("unchecked")
        java.util.ListIterator<java.lang.String>[] strItorArray2 = (java.util.ListIterator<java.lang.String>[]) listIteratorArray1;
        java.util.ListIterator<java.lang.String> strItor3 = org.apache.commons.lang3.ObjectUtils.mode(strItorArray2);
        org.junit.Assert.assertNotNull(listIteratorArray1);
        org.junit.Assert.assertArrayEquals(listIteratorArray1, new java.util.ListIterator[] {});
        org.junit.Assert.assertNotNull(strItorArray2);
        org.junit.Assert.assertArrayEquals(strItorArray2, new java.util.ListIterator[] {});
        org.junit.Assert.assertNull(strItor3);
    }

    @Test
    public void test1743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1743");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (byte) 0, (byte) 0 };
        java.lang.Object obj3 = org.apache.commons.lang3.ObjectUtils.firstNonNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0, 0]");
        org.junit.Assert.assertEquals("'" + obj3 + "' != '" + (byte) 0 + "'", obj3, (byte) 0);
    }

    @Test
    public void test1744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1744");
        java.lang.reflect.Type type0 = null;
        java.lang.reflect.Type type1 = null;
        java.lang.reflect.Type type2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(type0, type1);
        org.junit.Assert.assertNull(type2);
    }

    @Test
    public void test1745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1745");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 10.0f);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 10.0d + "'", double1 == 10.0d);
    }

    @Test
    public void test1746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1746");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer0 = null;
        java.lang.Class<org.apache.commons.lang3.text.StrTokenizer> strTokenizerClass1 = org.apache.commons.lang3.ObjectUtils.getClass(strTokenizer0);
        org.junit.Assert.assertNull(strTokenizerClass1);
    }

    @Test
    public void test1747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1747");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.Class<java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>> wildcardClassOfFieldClass1 = org.apache.commons.lang3.ObjectUtils.getClass(wildcardClassOfField0);
        org.junit.Assert.assertNull(wildcardClassOfFieldClass1);
    }

    @Test
    public void test1748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1748");
        java.lang.String[] strArray5 = new java.lang.String[] { "", "hi!", "", "", "hi!" };
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.max(strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "", "hi!", "", "", "hi!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test1749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1749");
        java.lang.Object[] objArray4 = new java.lang.Object[] { true, 1L, (short) -1, 100.0d };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[true, 1, -1, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[true, 1, -1, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1750");
        java.util.stream.BaseStream[] baseStreamArray1 = new java.util.stream.BaseStream[0];
        @SuppressWarnings("unchecked")
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[] intBaseStreamArray2 = (java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[]) baseStreamArray1;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream3 = org.apache.commons.lang3.ObjectUtils.firstNonNull((java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[]) baseStreamArray1);
        org.junit.Assert.assertNotNull(baseStreamArray1);
        org.junit.Assert.assertArrayEquals(baseStreamArray1, new java.util.stream.BaseStream[] {});
        org.junit.Assert.assertNotNull(intBaseStreamArray2);
        org.junit.Assert.assertArrayEquals(intBaseStreamArray2, new java.util.stream.BaseStream[] {});
        org.junit.Assert.assertNull(intBaseStream3);
    }

    @Test
    public void test1751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1751");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 10L, '4' };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[10, 4]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[10, 4]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1752");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 10);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 10.0f + "'", float1 == 10.0f);
    }

    @Test
    public void test1753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1753");
        java.lang.String[] strArray2 = new java.lang.String[] { "hi!", "" };
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.min(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1754");
        java.lang.Class<java.lang.Object> objClass1 = org.apache.commons.lang3.ObjectUtils.getClass((java.lang.Object) 1.0f);
        org.junit.Assert.assertNotNull(objClass1);
    }

    @Test
    public void test1755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1755");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (short) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test1756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1756");
        java.io.Reader reader0 = null;
        java.io.Reader reader1 = org.apache.commons.lang3.ObjectUtils.clone(reader0);
        org.junit.Assert.assertNull(reader1);
    }

    @Test
    public void test1757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1757");
        int int2 = org.apache.commons.lang3.ObjectUtils.compare("hi!", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 3 + "'", int2 == 3);
    }

    @Test
    public void test1758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1758");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 100);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 100.0d + "'", double1 == 100.0d);
    }

    @Test
    public void test1759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1759");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (byte) 1);
// flaky "7) test1759(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "117f8659" + "'", str1, "117f8659");
    }

    @Test
    public void test1760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1760");
        java.lang.Object[] objArray3 = new java.lang.Object[] { '#', 'a', 10.0d };
        int int4 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[#, a, 10.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[#, a, 10.0]");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1076167553 + "'", int4 == 1076167553);
    }

    @Test
    public void test1761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1761");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1762");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[] supplierArray4 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4;
        java.util.function.Supplier[] supplierArray7 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray8 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray7;
        java.util.function.Supplier[] supplierArray10 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray11 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray10;
        java.util.function.Supplier[] supplierArray13 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray14 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray13;
        java.util.function.Supplier[] supplierArray16 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray17 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray16;
        java.util.function.Supplier[][] supplierArray19 = new java.util.function.Supplier[6][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray20 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray19;
        serializableSupplierArray20[0] = supplierArray1;
        serializableSupplierArray20[1] = serializableSupplierArray5;
        serializableSupplierArray20[2] = supplierArray7;
        serializableSupplierArray20[3] = serializableSupplierArray11;
        serializableSupplierArray20[4] = serializableSupplierArray14;
        serializableSupplierArray20[5] = serializableSupplierArray17;
        java.util.function.Supplier[][] supplierArray34 = new java.util.function.Supplier[0][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray35 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray34;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray36 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(serializableSupplierArray20, serializableSupplierArray35);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray4);
        org.junit.Assert.assertArrayEquals(supplierArray4, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray5);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray5, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray7);
        org.junit.Assert.assertArrayEquals(supplierArray7, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray8);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray8, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray10);
        org.junit.Assert.assertArrayEquals(supplierArray10, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray11);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray11, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray13);
        org.junit.Assert.assertArrayEquals(supplierArray13, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray14);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray14, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray16);
        org.junit.Assert.assertArrayEquals(supplierArray16, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray17);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray17, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray19);
        org.junit.Assert.assertNotNull(serializableSupplierArray20);
        org.junit.Assert.assertNotNull(supplierArray34);
        org.junit.Assert.assertArrayEquals(supplierArray34, new java.util.function.Supplier[][] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray35);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray35, new java.util.function.Supplier[][] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray36);
    }

    @Test
    public void test1763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1763");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.invoke.TypeDescriptor.OfField[] ofFieldArray2 = new java.lang.invoke.TypeDescriptor.OfField[1];
        @SuppressWarnings("unchecked")
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>[] wildcardClassOfFieldArray3 = (java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>[]) ofFieldArray2;
        wildcardClassOfFieldArray3[0] = wildcardClassOfField0;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField6 = org.apache.commons.lang3.ObjectUtils.firstNonNull(wildcardClassOfFieldArray3);
        org.junit.Assert.assertNotNull(ofFieldArray2);
        org.junit.Assert.assertArrayEquals(ofFieldArray2, new java.lang.invoke.TypeDescriptor.OfField[] { null });
        org.junit.Assert.assertNotNull(wildcardClassOfFieldArray3);
        org.junit.Assert.assertArrayEquals(wildcardClassOfFieldArray3, new java.lang.invoke.TypeDescriptor.OfField[] { null });
        org.junit.Assert.assertNull(wildcardClassOfField6);
    }

    @Test
    public void test1764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1764");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (-1));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ffffffff" + "'", str1, "ffffffff");
    }

    @Test
    public void test1765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1765");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1766");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1767");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 0, 100.0f, 1.0f };
        int int4 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0, 100.0, 1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0, 100.0, 1.0]");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1438151775 + "'", int4 == 1438151775);
    }

    @Test
    public void test1768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1768");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier6 = null;
        java.util.function.Supplier[] supplierArray8 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray9 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray8;
        serializableSupplierArray9[0] = serializableSupplier6;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier12 = null;
        java.util.function.Supplier[] supplierArray14 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray15 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray14;
        serializableSupplierArray15[0] = serializableSupplier12;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier18 = null;
        java.util.function.Supplier[] supplierArray20 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray21 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray20;
        serializableSupplierArray21[0] = serializableSupplier18;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier24 = null;
        java.util.function.Supplier[] supplierArray26 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray27 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray26;
        serializableSupplierArray27[0] = serializableSupplier24;
        java.util.function.Supplier[][] supplierArray31 = new java.util.function.Supplier[5][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray32 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray31;
        serializableSupplierArray32[0] = serializableSupplierArray3;
        serializableSupplierArray32[1] = serializableSupplierArray9;
        serializableSupplierArray32[2] = serializableSupplierArray15;
        serializableSupplierArray32[3] = serializableSupplierArray21;
        serializableSupplierArray32[4] = serializableSupplierArray27;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray43 = org.apache.commons.lang3.ObjectUtils.CONST(serializableSupplierArray32);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray8);
        org.junit.Assert.assertArrayEquals(supplierArray8, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray9);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray9, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray14);
        org.junit.Assert.assertArrayEquals(supplierArray14, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray15);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray15, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray20);
        org.junit.Assert.assertArrayEquals(supplierArray20, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray21);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray21, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray26);
        org.junit.Assert.assertArrayEquals(supplierArray26, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray27);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray27, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray31);
        org.junit.Assert.assertNotNull(serializableSupplierArray32);
        org.junit.Assert.assertNotNull(serializableSupplierArray43);
    }

    @Test
    public void test1769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1769");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) (-1.0d));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1770");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0L, (java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1771");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        java.util.stream.BaseStream[] baseStreamArray2 = new java.util.stream.BaseStream[1];
        @SuppressWarnings("unchecked")
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[] intBaseStreamArray3 = (java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[]) baseStreamArray2;
        intBaseStreamArray3[0] = intBaseStream0;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream6 = org.apache.commons.lang3.ObjectUtils.mode(intBaseStreamArray3);
        org.junit.Assert.assertNotNull(baseStreamArray2);
        org.junit.Assert.assertArrayEquals(baseStreamArray2, new java.util.stream.BaseStream[] { null });
        org.junit.Assert.assertNotNull(intBaseStreamArray3);
        org.junit.Assert.assertArrayEquals(intBaseStreamArray3, new java.util.stream.BaseStream[] { null });
        org.junit.Assert.assertNull(intBaseStream6);
    }

    @Test
    public void test1772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1772");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 1.0f, 1.0d, 0.0f, 10.0f };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[1.0, 1.0, 0.0, 10.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[1.0, 1.0, 0.0, 10.0]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1773");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 100.0f, 10, 100.0f, (byte) -1, (-1.0d), (-1.0f) };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[100.0, 10, 100.0, -1, -1.0, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[100.0, 10, 100.0, -1, -1.0, -1.0]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1774");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (byte) 10, (-1.0f), "hi!", "", (short) 100, '#' };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[10, -1.0, hi!, , 100, #]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[10, -1.0, hi!, , 100, #]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1775");
        java.io.Writer writer0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(writer0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1776");
        java.lang.Class<java.lang.Comparable<java.lang.String>> strComparableClass1 = org.apache.commons.lang3.ObjectUtils.getClass((java.lang.Comparable<java.lang.String>) "");
        org.junit.Assert.assertNotNull(strComparableClass1);
    }

    @Test
    public void test1777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1777");
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray0 = new org.apache.commons.lang3.ObjectUtils[] {};
        org.apache.commons.lang3.ObjectUtils objectUtils1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(objectUtilsArray0);
        org.junit.Assert.assertNotNull(objectUtilsArray0);
        org.junit.Assert.assertArrayEquals(objectUtilsArray0, new org.apache.commons.lang3.ObjectUtils[] {});
        org.junit.Assert.assertNull(objectUtils1);
    }

    @Test
    public void test1778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1778");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (byte) 100);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "64" + "'", str1, "64");
    }

    @Test
    public void test1779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1779");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Appendable appendable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(appendable0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1780");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1781");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 100, false, 100 };
        int int4 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100, false, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100, false, 100]");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 164338 + "'", int4 == 164338);
    }

    @Test
    public void test1782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1782");
        java.lang.Cloneable[] cloneableArray0 = new java.lang.Cloneable[] {};
        java.lang.Cloneable cloneable1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(cloneableArray0);
        org.junit.Assert.assertNotNull(cloneableArray0);
        org.junit.Assert.assertArrayEquals(cloneableArray0, new java.lang.Cloneable[] {});
        org.junit.Assert.assertNull(cloneable1);
    }

    @Test
    public void test1783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1783");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (short) 100, 0 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[100, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[100, 0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1784");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(strBuilder0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1785");
        java.util.function.Supplier<java.lang.Readable> readableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.Readable>[] readableSupplierArray3 = (java.util.function.Supplier<java.lang.Readable>[]) supplierArray2;
        readableSupplierArray3[0] = readableSupplier0;
        java.lang.Readable readable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(readableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(readableSupplierArray3);
        org.junit.Assert.assertArrayEquals(readableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(readable6);
    }

    @Test
    public void test1786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1786");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (short) 10);
    }

    @Test
    public void test1787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1787");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 10.0f);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1788");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 10L, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1789");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1790");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "hi!", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.max(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "hi!", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test1791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1791");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 0L);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1792");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) (short) 100);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 100 + "'", int1 == 100);
    }

    @Test
    public void test1793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1793");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (byte) 0);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 0 + "'", byte1 == (byte) 0);
    }

    @Test
    public void test1794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1794");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1795");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1796");
        java.util.ListIterator<java.lang.String> strItor0 = null;
        java.util.ListIterator<java.lang.String> strItor1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(strItor0);
        org.junit.Assert.assertNull(strItor1);
    }

    @Test
    public void test1797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1797");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (byte) 10 };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[10]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1798");
        java.util.stream.IntStream[] intStreamArray0 = new java.util.stream.IntStream[] {};
        java.util.stream.IntStream intStream1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(intStreamArray0);
        org.junit.Assert.assertNotNull(intStreamArray0);
        org.junit.Assert.assertArrayEquals(intStreamArray0, new java.util.stream.IntStream[] {});
        org.junit.Assert.assertNull(intStream1);
    }

    @Test
    public void test1799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1799");
        java.lang.Cloneable cloneable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Cloneable cloneable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(cloneable0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1800");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (-1L), (java.lang.Object) 100.0d);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1801");
        java.lang.Class<?> wildcardClass0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(wildcardClass0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1802");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT(1);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 1 + "'", short1 == (short) 1);
    }

    @Test
    public void test1803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1803");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1804");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (short) -1, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1" + "'", str2, "-1");
    }

    @Test
    public void test1805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1805");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.Object obj1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, obj1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1806");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "", "hi!" };
        java.lang.String[][] strArray14 = new java.lang.String[][] { strArray6, strArray13 };
        java.lang.String[] strArray15 = org.apache.commons.lang3.ObjectUtils.mode(strArray14);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!", "hi!", "hi!", "hi!", "", "hi!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertNull(strArray15);
    }

    @Test
    public void test1807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1807");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1808");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) (byte) -1);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) -1 + "'", short1 == (short) -1);
    }

    @Test
    public void test1809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1809");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 0L, 0L };
        int int3 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0, 0]");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 961 + "'", int3 == 961);
    }

    @Test
    public void test1810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1810");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 1L);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 1.0f + "'", float1 == 1.0f);
    }

    @Test
    public void test1811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1811");
        char[] charArray5 = new char[] { 'a', '4', 'a', 'a', '#' };
        char[] charArray11 = new char[] { 'a', '4', 'a', 'a', '#' };
        char[] charArray17 = new char[] { 'a', '4', 'a', 'a', '#' };
        char[][] charArray18 = new char[][] { charArray5, charArray11, charArray17 };
        char[][] charArray19 = org.apache.commons.lang3.ObjectUtils.clone(charArray18);
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { 'a', '4', 'a', 'a', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', '4', 'a', 'a', '#' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { 'a', '4', 'a', 'a', '#' });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertNotNull(charArray19);
    }

    @Test
    public void test1812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1812");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) "hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "19340" + "'", str1, "19340");
    }

    @Test
    public void test1813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1813");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!", "hi!", "hi!", "", "" };
        java.lang.Comparable<java.lang.String> strComparable6 = org.apache.commons.lang3.ObjectUtils.mode((java.lang.Comparable<java.lang.String>[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!", "hi!", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + strComparable6 + "' != '" + "hi!" + "'", strComparable6, "hi!");
    }

    @Test
    public void test1814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1814");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 0L);
    }

    @Test
    public void test1815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1815");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) '4');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 52 + "'", int1 == 52);
    }

    @Test
    public void test1816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1816");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray0 = new java.lang.reflect.GenericDeclaration[] {};
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray1 = org.apache.commons.lang3.ObjectUtils.CONST(genericDeclarationArray0);
        org.junit.Assert.assertNotNull(genericDeclarationArray0);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray0, new java.lang.reflect.GenericDeclaration[] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[] {});
    }

    @Test
    public void test1817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1817");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1818");
        java.util.stream.IntStream intStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.stream.IntStream intStream2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(intStream0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1819");
        java.lang.constant.ConstantDesc constantDesc1 = org.apache.commons.lang3.ObjectUtils.clone((java.lang.constant.ConstantDesc) 0.0f);
        org.junit.Assert.assertNull(constantDesc1);
    }

    @Test
    public void test1820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1820");
        java.lang.String[] strArray3 = new java.lang.String[] { "hi!", "hi!", "hi!" };
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.min(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "hi!", "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test1821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1821");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 100.0d, (short) 10, (-1L), (-1), 100 };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[100.0, 10, -1, -1, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[100.0, 10, -1, -1, 100]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1822");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1823");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) ' ');
// flaky "8) test1823(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "5d042837" + "'", str1, "5d042837");
    }

    @Test
    public void test1824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1824");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.ObjectUtils.getIfNull((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test1825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1825");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (short) 100, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100" + "'", str2, "100");
    }

    @Test
    public void test1826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1826");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        // The following exception was thrown during execution in test generation
        try {
            java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.util.function.Supplier<java.io.Serializable>[]) supplierArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: object");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
    }

    @Test
    public void test1827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1827");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (-1.0f));
// flaky "9) test1827(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "271cfc20" + "'", str1, "271cfc20");
    }

    @Test
    public void test1828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1828");
        java.io.Closeable[] closeableArray0 = new java.io.Closeable[] {};
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] {};
        java.io.Closeable[][] closeableArray2 = new java.io.Closeable[][] { closeableArray0, closeableArray1 };
        java.io.Closeable[] closeableArray3 = org.apache.commons.lang3.ObjectUtils.firstNonNull(closeableArray2);
        org.junit.Assert.assertNotNull(closeableArray0);
        org.junit.Assert.assertArrayEquals(closeableArray0, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertNotNull(closeableArray3);
        org.junit.Assert.assertArrayEquals(closeableArray3, new java.io.Closeable[] {});
    }

    @Test
    public void test1829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1829");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 0.0f, 100.0d, 0L };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0.0, 100.0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0.0, 100.0, 0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1830");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1831");
        java.lang.String[] strArray6 = new java.lang.String[] { "", "hi!", "", "", "", "" };
        java.lang.String[] strArray7 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "hi!", "", "", "", "" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "hi!", "", "", "", "" });
    }

    @Test
    public void test1832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1832");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (-1L));
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + (-1.0d) + "'", double1 == (-1.0d));
    }

    @Test
    public void test1833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1833");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 'a');
    }

    @Test
    public void test1834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1834");
        java.lang.Class<?> wildcardClass0 = null;
        java.lang.Class<?> wildcardClass1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(wildcardClass0);
        org.junit.Assert.assertNull(wildcardClass1);
    }

    @Test
    public void test1835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1835");
        java.io.Reader reader0 = null;
        java.io.Reader reader1 = null;
        java.io.Reader reader2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(reader0, reader1);
        org.junit.Assert.assertNull(reader2);
    }

    @Test
    public void test1836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1836");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 0.0d, (java.lang.Object) 100.0f);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1837");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 1.0f, (-1.0f), (short) 0, 100, "hi!", ' ' };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[1.0, -1.0, 0, 100, hi!,  ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[1.0, -1.0, 0, 100, hi!,  ]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1838");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 1L, 100, (byte) 1 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[1, 100, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[1, 100, 1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1839");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) ' ', (java.lang.Object) "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1840");
        java.lang.Object obj0 = null;
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray(obj0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1841");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 100.0d, "" };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[100.0, ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[100.0, ]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1842");
        java.util.function.Supplier<java.io.Writer> writerSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Writer>[] writerSupplierArray3 = (java.util.function.Supplier<java.io.Writer>[]) supplierArray2;
        writerSupplierArray3[0] = writerSupplier0;
        java.io.Writer writer6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(writerSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(writerSupplierArray3);
        org.junit.Assert.assertArrayEquals(writerSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(writer6);
    }

    @Test
    public void test1843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1843");
        java.util.function.Supplier<java.lang.constant.Constable> constableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.constant.Constable>[] constableSupplierArray3 = (java.util.function.Supplier<java.lang.constant.Constable>[]) supplierArray2;
        constableSupplierArray3[0] = constableSupplier0;
        java.lang.constant.Constable constable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(constableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(constableSupplierArray3);
        org.junit.Assert.assertArrayEquals(constableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(constable6);
    }

    @Test
    public void test1844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1844");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1845");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        java.lang.StringBuilder[] stringBuilderArray2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(stringBuilderArray1);
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
        org.junit.Assert.assertNotNull(stringBuilderArray2);
        org.junit.Assert.assertArrayEquals(stringBuilderArray2, new java.lang.StringBuilder[] { null });
    }

    @Test
    public void test1846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1846");
        java.lang.StringBuffer[] stringBufferArray0 = new java.lang.StringBuffer[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuffer stringBuffer1 = org.apache.commons.lang3.ObjectUtils.median(stringBufferArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The validated array is empty");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBufferArray0);
        org.junit.Assert.assertArrayEquals(stringBufferArray0, new java.lang.StringBuffer[] {});
    }

    @Test
    public void test1847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1847");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 100.0f, (-1.0d), true, (-1L), 1.0f };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[100.0, -1.0, true, -1, 1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[100.0, -1.0, true, -1, 1.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1848");
        java.lang.Object[] objArray6 = new java.lang.Object[] { '#', 0, 10, (short) 10, "hi!", 1L };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[#, 0, 10, 10, hi!, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[#, 0, 10, 10, hi!, 1]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1849");
        java.lang.Object[] objArray2 = new java.lang.Object[] { false, (-1L) };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[false, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[false, -1]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1850");
        java.lang.Object[] objArray1 = new java.lang.Object[] { false };
        int int2 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[false]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[false]");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1268 + "'", int2 == 1268);
    }

    @Test
    public void test1851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1851");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 10.0f, (java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1852");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test1853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1853");
        java.lang.Object[] objArray5 = new java.lang.Object[] { '4', 10, (byte) 1, (short) 100, 10.0f };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[4, 10, 1, 100, 10.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[4, 10, 1, 100, 10.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1854");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (byte) 100, (java.lang.Object) 10.0f);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1855");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (short) 100, (java.lang.Object) 0.0f);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1856");
        java.lang.Object[] objArray5 = new java.lang.Object[] { (short) 100, 100.0d, 10L, 10, (byte) 0 };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[100, 100.0, 10, 10, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[100, 100.0, 10, 10, 0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1857");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (-1.0f), (java.lang.Object) 1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1858");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[] supplierArray4 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4;
        java.util.function.Supplier[][] supplierArray7 = new java.util.function.Supplier[2][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray8 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray7;
        serializableSupplierArray8[0] = serializableSupplierArray2;
        serializableSupplierArray8[1] = serializableSupplierArray5;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray14 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(serializableSupplierArray8, "");
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray4);
        org.junit.Assert.assertArrayEquals(supplierArray4, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray5);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray5, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray7);
        org.junit.Assert.assertNotNull(serializableSupplierArray8);
        org.junit.Assert.assertNotNull(serializableSupplierArray14);
    }

    @Test
    public void test1859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1859");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) 1, (-1L), (-1.0d), "hi!", 0.0f, (short) 100 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[1, -1, -1.0, hi!, 0.0, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[1, -1, -1.0, hi!, 0.0, 100]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1860");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) "hi!", (java.lang.Object) "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1861");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0L, (java.lang.Object) 10);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1862");
        java.lang.Object obj1 = null;
        java.lang.Object obj2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.lang.Object) "hi!", obj1);
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "hi!" + "'", obj2, "hi!");
    }

    @Test
    public void test1863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1863");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier6 = null;
        java.util.function.Supplier[] supplierArray8 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray9 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray8;
        serializableSupplierArray9[0] = serializableSupplier6;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier12 = null;
        java.util.function.Supplier[] supplierArray14 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray15 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray14;
        serializableSupplierArray15[0] = serializableSupplier12;
        java.util.function.Supplier<java.io.Serializable> serializableSupplier18 = null;
        java.util.function.Supplier[] supplierArray20 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray21 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray20;
        serializableSupplierArray21[0] = serializableSupplier18;
        java.util.function.Supplier[][] supplierArray25 = new java.util.function.Supplier[4][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray26 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray25;
        serializableSupplierArray26[0] = serializableSupplierArray3;
        serializableSupplierArray26[1] = serializableSupplierArray9;
        serializableSupplierArray26[2] = serializableSupplierArray15;
        serializableSupplierArray26[3] = serializableSupplierArray21;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray35 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(serializableSupplierArray26);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray8);
        org.junit.Assert.assertArrayEquals(supplierArray8, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray9);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray9, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray14);
        org.junit.Assert.assertArrayEquals(supplierArray14, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray15);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray15, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray20);
        org.junit.Assert.assertArrayEquals(supplierArray20, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray21);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray21, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArray25);
        org.junit.Assert.assertNotNull(serializableSupplierArray26);
        org.junit.Assert.assertNotNull(serializableSupplierArray35);
    }

    @Test
    public void test1864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1864");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) (-1.0f));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1865");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) 'a');
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 97L + "'", long1 == 97L);
    }

    @Test
    public void test1866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1866");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1867");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[] supplierArray4 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray6 = org.apache.commons.lang3.ObjectUtils.getIfNull((java.util.function.Supplier<java.io.Serializable>[]) supplierArray1, (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray4);
        org.junit.Assert.assertArrayEquals(supplierArray4, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray5);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray5, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray6);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray6, new java.util.function.Supplier[] {});
    }

    @Test
    public void test1868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1868");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 'a');
// flaky "10) test1868(org.apache.commons.lang3.ObjectUtilsRandoopTest3)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "330bba7c" + "'", str1, "330bba7c");
    }

    @Test
    public void test1869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1869");
        java.lang.Object[] objArray5 = new java.lang.Object[] { ' ', 1.0d, 10.0f, 0.0d, (byte) -1 };
        int int6 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[ , 1.0, 10.0, 0.0, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[ , 1.0, 10.0, 0.0, -1]");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-156776258) + "'", int6 == (-156776258));
    }

    @Test
    public void test1870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1870");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1871");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 'a', (byte) 1, (-1L), 'a' };
        java.util.function.Supplier<java.lang.String> strSupplier5 = null;
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.toString(objArray4, strSupplier5);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[a, 1, -1, a]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[a, 1, -1, a]");
    }

    @Test
    public void test1872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1872");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1873");
        java.lang.Readable readable0 = null;
        java.lang.Readable readable1 = null;
        java.lang.Readable readable2 = org.apache.commons.lang3.ObjectUtils.getIfNull(readable0, readable1);
        org.junit.Assert.assertNull(readable2);
    }

    @Test
    public void test1874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1874");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(strBuilder0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1875");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 100.0d, 100, "hi!" };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100.0, 100, hi!]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100.0, 100, hi!]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1876");
        java.lang.Object[] objArray5 = new java.lang.Object[] { "", 1.0f, (-1.0f), 1, 100.0d };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[, 1.0, -1.0, 1, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[, 1.0, -1.0, 1, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1877");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 10L, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10" + "'", str2, "10");
    }

    @Test
    public void test1878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1878");
        java.lang.Readable readable0 = null;
        java.lang.Class<java.lang.Readable> readableClass1 = org.apache.commons.lang3.ObjectUtils.getClass(readable0);
        org.junit.Assert.assertNull(readableClass1);
    }

    @Test
    public void test1879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1879");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (byte) -1);
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + (-1L) + "'", long1 == (-1L));
    }

    @Test
    public void test1880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1880");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) (short) 0);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 0 + "'", short1 == (short) 0);
    }

    @Test
    public void test1881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1881");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[] supplierArray4 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4;
        java.util.function.Supplier[] supplierArray7 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray8 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray7;
        java.util.function.Supplier[][] supplierArray10 = new java.util.function.Supplier[3][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray11 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray10;
        serializableSupplierArray11[0] = serializableSupplierArray2;
        serializableSupplierArray11[1] = serializableSupplierArray5;
        serializableSupplierArray11[2] = supplierArray7;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray19 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(serializableSupplierArray11, "");
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray4);
        org.junit.Assert.assertArrayEquals(supplierArray4, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray5);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray5, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray7);
        org.junit.Assert.assertArrayEquals(supplierArray7, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray8);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray8, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray10);
        org.junit.Assert.assertNotNull(serializableSupplierArray11);
        org.junit.Assert.assertNotNull(serializableSupplierArray19);
    }

    @Test
    public void test1882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1882");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 1 };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[1]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1883");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (short) 1 };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[1]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1884");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (-1L), 100.0d };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[-1, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[-1, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1885");
        java.lang.Object[] objArray6 = new java.lang.Object[] { "", "", '#', 10.0f, 100, 1 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[, , #, 10.0, 100, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[, , #, 10.0, 100, 1]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1886");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (short) 100);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 100.0d + "'", double1 == 100.0d);
    }

    @Test
    public void test1887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1887");
        java.lang.Object[] objArray5 = new java.lang.Object[] { '#', true, '#', 10.0d, 'a' };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.allNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[#, true, #, 10.0, a]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[#, true, #, 10.0, a]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1888");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1889");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1890");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (-1L), (java.lang.Object) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1891");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strBuilder0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1892");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 10.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1893");
        java.util.function.Supplier<java.lang.reflect.AnnotatedElement> annotatedElementSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.reflect.AnnotatedElement>[] annotatedElementSupplierArray3 = (java.util.function.Supplier<java.lang.reflect.AnnotatedElement>[]) supplierArray2;
        annotatedElementSupplierArray3[0] = annotatedElementSupplier0;
        java.lang.reflect.AnnotatedElement annotatedElement6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(annotatedElementSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(annotatedElementSupplierArray3);
        org.junit.Assert.assertArrayEquals(annotatedElementSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(annotatedElement6);
    }

    @Test
    public void test1894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1894");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!", "hi!", "", "hi!", "", "" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.median(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!", "hi!", "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test1895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1895");
        java.util.stream.IntStream intStream0 = null;
        java.util.stream.IntStream intStream1 = org.apache.commons.lang3.ObjectUtils.CONST(intStream0);
        org.junit.Assert.assertNull(intStream1);
    }

    @Test
    public void test1896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1896");
        java.lang.String[] strArray0 = null;
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.max(strArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test1897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1897");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1898");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (short) -1);
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + (-1L) + "'", long1 == (-1L));
    }

    @Test
    public void test1899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest3.test1899");
        java.util.stream.IntStream intStream0 = null;
        java.util.stream.IntStream intStream1 = null;
        java.util.stream.IntStream intStream2 = org.apache.commons.lang3.ObjectUtils.getIfNull(intStream0, intStream1);
        org.junit.Assert.assertNull(intStream2);
    }
}
