package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSetUtilsRandoopTest2 {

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
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1001");
        java.lang.String[] strArray10 = new java.lang.String[] {};
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray10);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray10);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray10);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        java.lang.Class<?> wildcardClass21 = strArray10.getClass();
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1002");
        java.lang.String[] strArray7 = new java.lang.String[] {};
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        int int10 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1003");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1004");
        java.lang.String[] strArray6 = new java.lang.String[] {};
        int int7 = org.apache.commons.lang3.CharSetUtils.count("", strArray6);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.keep("", strArray6);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray6);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray6);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1005");
        java.lang.String[] strArray10 = new java.lang.String[] {};
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray10);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray10);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1006");
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "" };
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1007");
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!", "", "", "" };
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!", "", "", "" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1008");
        java.lang.String[] strArray8 = new java.lang.String[] { "hi!" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1009");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.Class<?> wildcardClass23 = strArray11.getClass();
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1010");
        java.lang.String[] strArray8 = new java.lang.String[] { "hi!" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1011");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!" };
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.delete("", strArray6);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray6);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray6);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray6);
        java.lang.Class<?> wildcardClass12 = strArray6.getClass();
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1012");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1013");
        java.lang.String[] strArray8 = new java.lang.String[] { "hi!" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.Class<?> wildcardClass16 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1014");
        java.lang.String[] strArray5 = new java.lang.String[] { "" };
        boolean boolean6 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        int int7 = org.apache.commons.lang3.CharSetUtils.count("", strArray5);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1015");
        java.lang.String[] strArray10 = new java.lang.String[] {};
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1016");
        java.lang.String[] strArray8 = new java.lang.String[] { "", "hi!", "hi!", "", "" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "hi!", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1017");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        boolean boolean15 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1018");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        int int25 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1019");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1020");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray14);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1021");
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!" };
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        boolean boolean13 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1022");
        java.lang.String[] strArray12 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1023");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        boolean boolean15 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1024");
        java.lang.String[] strArray8 = new java.lang.String[] { "" };
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        boolean boolean13 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1025");
        java.lang.String[] strArray5 = new java.lang.String[] {};
        int int6 = org.apache.commons.lang3.CharSetUtils.count("", strArray5);
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.keep("", strArray5);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray5);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray5);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("", strArray5);
        java.lang.Class<?> wildcardClass11 = strArray5.getClass();
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1026");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray14);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        int int25 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        boolean boolean26 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        java.lang.Class<?> wildcardClass29 = strArray14.getClass();
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(wildcardClass29);
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1027");
        java.lang.String[] strArray7 = new java.lang.String[] {};
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1028");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("", strArray14);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        int int27 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1029");
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "" };
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1030");
        java.lang.String[] strArray7 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        int int9 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        java.lang.Class<?> wildcardClass10 = strArray7.getClass();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1031");
        java.lang.String[] strArray7 = new java.lang.String[] {};
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray7);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray7);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.Class<?> wildcardClass15 = strArray7.getClass();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1032");
        java.lang.String[] strArray10 = new java.lang.String[] {};
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray10);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1033");
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!", "" };
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 3 + "'", int15 == 3);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1034");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1035");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1036");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1037");
        java.lang.String[] strArray6 = new java.lang.String[] {};
        int int7 = org.apache.commons.lang3.CharSetUtils.count("", strArray6);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.keep("", strArray6);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray6);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray6);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1038");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        boolean boolean15 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1039");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1040");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1041");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1042");
        java.lang.String[] strArray7 = new java.lang.String[] { "hi!" };
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray7);
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1043");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1044");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        boolean boolean27 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1045");
        java.lang.String[] strArray8 = new java.lang.String[] { "" };
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1046");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1047");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray12);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray12);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1048");
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "" };
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray10);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1049");
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        boolean boolean13 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 3 + "'", int14 == 3);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1050");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        int int25 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.Class<?> wildcardClass27 = strArray13.getClass();
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(wildcardClass27);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1051");
        java.lang.String[] strArray7 = new java.lang.String[] { "hi!" };
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray7);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.Class<?> wildcardClass14 = strArray7.getClass();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1052");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1053");
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!", "" };
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        int int24 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 3 + "'", int17 == 3);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 3 + "'", int24 == 3);
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1054");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!" };
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.delete("", strArray6);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray6);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray6);
        java.lang.Class<?> wildcardClass12 = strArray6.getClass();
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 3 + "'", int11 == 3);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1055");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1056");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.Class<?> wildcardClass23 = strArray11.getClass();
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1057");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray12);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1058");
        java.lang.String[] strArray8 = new java.lang.String[] { "hi!" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1059");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        int int23 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1060");
        java.lang.String[] strArray13 = new java.lang.String[] { "", "", "hi!", "", "" };
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "", "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1061");
        java.lang.String[] strArray11 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 3 + "'", int15 == 3);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1062");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1063");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray8);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        boolean boolean14 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        boolean boolean15 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1064");
        java.lang.String[] strArray3 = new java.lang.String[] { "hi!" };
        boolean boolean4 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray3);
        java.lang.String str5 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray3);
        java.lang.Class<?> wildcardClass6 = strArray3.getClass();
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1065");
        java.lang.String[] strArray12 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        java.lang.Class<?> wildcardClass20 = strArray12.getClass();
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1066");
        java.lang.String[] strArray7 = new java.lang.String[] { "hi!" };
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray7);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray7);
        java.lang.Class<?> wildcardClass14 = strArray7.getClass();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1067");
        java.lang.String[] strArray15 = new java.lang.String[] {};
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray15);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray15);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        boolean boolean26 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray15);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        int int29 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray15);
        java.lang.String str30 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.Class<?> wildcardClass31 = strArray15.getClass();
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1068");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1069");
        java.lang.String[] strArray10 = new java.lang.String[] {};
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray10);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray10);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray10);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray10);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray10);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1070");
        java.lang.String[] strArray5 = new java.lang.String[] {};
        int int6 = org.apache.commons.lang3.CharSetUtils.count("", strArray5);
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.keep("", strArray5);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray5);
        int int9 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray5);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1071");
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!", "" };
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 3 + "'", int13 == 3);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1072");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        int int24 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        boolean boolean26 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1073");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1074");
        java.lang.String[] strArray13 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.Class<?> wildcardClass22 = strArray13.getClass();
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 3 + "'", int21 == 3);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1075");
        java.lang.String[] strArray7 = new java.lang.String[] {};
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray7);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1076");
        java.lang.String[] strArray12 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1077");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1078");
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1079");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1080");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray12);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1081");
        java.lang.String[] strArray6 = new java.lang.String[] { "hi!" };
        boolean boolean7 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray6);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray6);
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray6);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray6);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1082");
        java.lang.String[] strArray7 = new java.lang.String[] { "hi!" };
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.delete("", strArray7);
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        boolean boolean11 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        boolean boolean13 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1083");
        java.lang.String[] strArray7 = new java.lang.String[] {};
        int int8 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray7);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        boolean boolean13 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray7);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1084");
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "" };
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1085");
        java.lang.String[] strArray15 = new java.lang.String[] {};
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray15);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray15);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("", strArray15);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray15);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray15);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        boolean boolean27 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray15);
        int int28 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray15);
        int int29 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray15);
        boolean boolean30 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray15);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1086");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray14);
        int int19 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray14);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray14);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray14);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1087");
        java.lang.String[] strArray4 = new java.lang.String[] { "" };
        boolean boolean5 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray4);
        boolean boolean6 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray4);
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1088");
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "" };
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        int int17 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 3 + "'", int17 == 3);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1089");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray12);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray12);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray12);
        java.lang.Class<?> wildcardClass25 = strArray12.getClass();
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1090");
        java.lang.String[] strArray12 = new java.lang.String[] {};
        int int13 = org.apache.commons.lang3.CharSetUtils.count("", strArray12);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray12);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray12);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray12);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray12);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray12);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.delete("", strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1091");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!" };
        boolean boolean6 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray5);
        boolean boolean7 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        boolean boolean9 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1092");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        boolean boolean12 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1093");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        boolean boolean16 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray9);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1094");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        boolean boolean17 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        int int23 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        boolean boolean24 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        int int25 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1095");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!", "" };
        java.lang.String str6 = org.apache.commons.lang3.CharSetUtils.delete("", strArray5);
        boolean boolean7 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1096");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1097");
        java.lang.String[] strArray17 = new java.lang.String[] {};
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray17);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray17);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray17);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.delete("", strArray17);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray17);
        int int23 = org.apache.commons.lang3.CharSetUtils.count("", strArray17);
        int int24 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray17);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray17);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.keep("", strArray17);
        boolean boolean27 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray17);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("", strArray17);
        boolean boolean29 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray17);
        int int30 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray17);
        int int31 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray17);
        java.lang.String str32 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray17);
        java.lang.String str33 = org.apache.commons.lang3.CharSetUtils.delete("", strArray17);
        java.lang.String str34 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray17);
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "hi!" + "'", str32, "hi!");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1098");
        java.lang.String[] strArray8 = new java.lang.String[] {};
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.keep("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray8);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray8);
        int int13 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray8);
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        boolean boolean15 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray8);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        java.lang.Class<?> wildcardClass17 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1099");
        java.lang.String[] strArray8 = new java.lang.String[] { "", "", "hi!", "", "hi!" };
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        int int11 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "", "hi!", "", "hi!" });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1100");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray13);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        int int24 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        boolean boolean26 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1101");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1102");
        java.lang.String[] strArray13 = new java.lang.String[] {};
        int int14 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.keep("", strArray13);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray13);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("", strArray13);
        int int18 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        int int20 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        boolean boolean21 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        int int22 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray13);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray13);
        int int25 = org.apache.commons.lang3.CharSetUtils.count("", strArray13);
        boolean boolean26 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray13);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1103");
        java.lang.String[] strArray15 = new java.lang.String[] {};
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray15);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("", strArray15);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray15);
        boolean boolean23 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray15);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        boolean boolean25 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray15);
        int int26 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray15);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str29 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str30 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1104");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1105");
        java.lang.String[] strArray5 = new java.lang.String[] {};
        int int6 = org.apache.commons.lang3.CharSetUtils.count("", strArray5);
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.keep("", strArray5);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.delete("", strArray5);
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray5);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray5);
        java.lang.Class<?> wildcardClass11 = strArray5.getClass();
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1106");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        int int15 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray11);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        boolean boolean20 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        int int21 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray11);
        boolean boolean22 = org.apache.commons.lang3.CharSetUtils.containsAny("hi!", strArray11);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1107");
        java.lang.String[] strArray14 = new java.lang.String[] {};
        int int15 = org.apache.commons.lang3.CharSetUtils.count("", strArray14);
        java.lang.String str16 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray14);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("", strArray14);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray14);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray14);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.delete("", strArray14);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray14);
        java.lang.Class<?> wildcardClass29 = strArray14.getClass();
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(wildcardClass29);
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1108");
        java.lang.String[] strArray9 = new java.lang.String[] {};
        int int10 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray9);
        java.lang.String str12 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray9);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.delete("", strArray9);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray9);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray9);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1109");
        java.lang.String[] strArray4 = new java.lang.String[] {};
        int int5 = org.apache.commons.lang3.CharSetUtils.count("", strArray4);
        int int6 = org.apache.commons.lang3.CharSetUtils.count("", strArray4);
        java.lang.String str7 = org.apache.commons.lang3.CharSetUtils.keep("", strArray4);
        java.lang.String str8 = org.apache.commons.lang3.CharSetUtils.keep("", strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1110");
        java.lang.String[] strArray8 = new java.lang.String[] { "hi!", "", "", "" };
        java.lang.String str9 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray8);
        boolean boolean10 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray8);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray8);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray8);
        java.lang.Class<?> wildcardClass13 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "hi!", "", "", "" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1111");
        java.lang.String[] strArray7 = new java.lang.String[] { "" };
        boolean boolean8 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray7);
        int int9 = org.apache.commons.lang3.CharSetUtils.count("", strArray7);
        java.lang.String str10 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray7);
        java.lang.String str11 = org.apache.commons.lang3.CharSetUtils.keep("", strArray7);
        int int12 = org.apache.commons.lang3.CharSetUtils.count("hi!", strArray7);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1112");
        java.lang.String[] strArray11 = new java.lang.String[] {};
        int int12 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str13 = org.apache.commons.lang3.CharSetUtils.keep("", strArray11);
        java.lang.String str14 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str15 = org.apache.commons.lang3.CharSetUtils.delete("", strArray11);
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray11);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.delete("hi!", strArray11);
        boolean boolean18 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray11);
        java.lang.String str19 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray11);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray11);
        java.lang.Class<?> wildcardClass23 = strArray11.getClass();
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSetUtilsRandoopTest2.test1113");
        java.lang.String[] strArray15 = new java.lang.String[] {};
        int int16 = org.apache.commons.lang3.CharSetUtils.count("", strArray15);
        java.lang.String str17 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str18 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        boolean boolean19 = org.apache.commons.lang3.CharSetUtils.containsAny("", strArray15);
        java.lang.String str20 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str21 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str22 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str23 = org.apache.commons.lang3.CharSetUtils.keep("", strArray15);
        java.lang.String str24 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str25 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str26 = org.apache.commons.lang3.CharSetUtils.squeeze("hi!", strArray15);
        java.lang.String str27 = org.apache.commons.lang3.CharSetUtils.keep("hi!", strArray15);
        java.lang.String str28 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str29 = org.apache.commons.lang3.CharSetUtils.squeeze("", strArray15);
        java.lang.String str30 = org.apache.commons.lang3.CharSetUtils.delete("", strArray15);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
    }
}

