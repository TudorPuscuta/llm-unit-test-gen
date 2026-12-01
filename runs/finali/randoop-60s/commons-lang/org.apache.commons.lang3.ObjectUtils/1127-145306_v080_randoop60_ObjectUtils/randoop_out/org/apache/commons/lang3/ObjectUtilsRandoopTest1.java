package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ObjectUtilsRandoopTest1 {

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
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test501");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.append(' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        boolean boolean16 = strBuilder14.contains(strMatcher15);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test502");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendAll(closeableArray5);
        boolean boolean8 = strBuilder1.startsWith("2cbac8c8");
        char[] charArray9 = strBuilder1.toCharArray();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] {});
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test503");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.io.Writer writer16 = strBuilder1.asWriter();
        java.io.Writer writer17 = strBuilder1.asWriter();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(writer16);
        org.junit.Assert.assertNotNull(writer17);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test504");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding(50, '4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.replace((int) (byte) 32, 9, "ed870c0");
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex > endIndex");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test505");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        int int25 = strBuilder23.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.setNewLineText("hi!");
        boolean boolean29 = strBuilder23.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder23.appendSeparator('a', (int) (short) -1);
        int int34 = strBuilder23.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder23.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder38 = strBuilder23.toStringBuilder();
        java.lang.StringBuilder stringBuilder39 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder38);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder21.appendln(stringBuilder39);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer43 = strBuilder42.toStringBuffer();
        char[] charArray50 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder42.appendln(charArray50);
        java.lang.String str53 = strBuilder42.leftString(32);
        boolean boolean54 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder21, (java.lang.Object) str53);
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder56.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder56, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder56.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder62.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder62.setNullText("47f3a974");
        boolean boolean68 = strBuilder21.equalsIgnoreCase(strBuilder67);
        java.io.Writer writer69 = strBuilder21.asWriter();
        java.util.stream.IntStream intStream70 = strBuilder21.codePoints();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(stringBuilder38);
        org.junit.Assert.assertEquals(stringBuilder38.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder39);
        org.junit.Assert.assertEquals(stringBuilder39.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(stringBuffer43);
        org.junit.Assert.assertEquals(stringBuffer43.toString(), "");
        org.junit.Assert.assertNotNull(charArray50);
        org.junit.Assert.assertArrayEquals(charArray50, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "##4aa4\r\n" + "'", str53, "##4aa4\r\n");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(writer69);
        org.junit.Assert.assertNotNull(intStream70);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test506");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder11.clear();
        boolean boolean14 = strBuilder12.startsWith("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.appendSeparator(' ', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder17.appendln(stringBuilder40);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertEquals(stringBuilder40.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "1) test506(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "4161d961" + "'", str42, "4161d961");
        org.junit.Assert.assertNotNull(strBuilder43);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test507");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder13.setLength(0);
        int int17 = strBuilder13.lastIndexOf(' ');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test508");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder12, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer19 = strBuilder12.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer19, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder24.replaceFirst("6c18bbf1", "de8e992e");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder29.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder29, (java.lang.Object) (short) 0);
        boolean boolean34 = strBuilder24.equals(strBuilder29);
        org.apache.commons.lang3.text.StrMatcher strMatcher35 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder24.deleteFirst(strMatcher35);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder24.append((double) 100L);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        int int42 = strBuilder40.lastIndexOf(' ');
        java.util.stream.IntStream intStream43 = strBuilder40.codePoints();
        java.io.Closeable[] closeableArray44 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder40.appendAll(closeableArray44);
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder38.appendWithSeparators((java.lang.Object[]) closeableArray44, "4db0574f");
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = new org.apache.commons.lang3.text.StrBuilder("");
        int int51 = strBuilder49.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder49.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder53.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder53.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder58.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder58, (java.lang.Object) (short) 0);
        java.lang.String str63 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder58);
        org.apache.commons.lang3.text.StrBuilder strBuilder66 = strBuilder58.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder56.appendln(strBuilder58);
        org.apache.commons.lang3.text.StrBuilder strBuilder69 = strBuilder58.append((long) 0);
        boolean boolean70 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) closeableArray44, (java.lang.Object) strBuilder58);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strTokenizer19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertNotNull(intStream43);
        org.junit.Assert.assertNotNull(closeableArray44);
        org.junit.Assert.assertArrayEquals(closeableArray44, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + (-1) + "'", int51 == (-1));
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder56);
        org.junit.Assert.assertNotNull(strBuilder60);
// flaky "2) test508(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str63 + "' != '" + "7c49936" + "'", str63, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder66);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test509");
        // The following exception was thrown during execution in test generation
        try {
            short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT(129555140);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Supplied value must be a valid byte literal between -32768 and 32767: [129555140]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test510");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder15.setNewLineText("hi!");
        boolean boolean21 = strBuilder15.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder15.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder24.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder25.setNewLineText("hi!");
        java.io.Reader reader28 = strBuilder25.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder25.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder13.append((java.lang.CharSequence) strBuilder29);
        int int32 = strBuilder29.lastIndexOf("18013160");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(reader28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test511");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(1752081241);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1752081241 + "'", int1 == 1752081241);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test512");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        java.io.Writer writer20 = strBuilder1.asWriter();
        java.lang.Class<java.lang.Appendable> appendableClass21 = org.apache.commons.lang3.ObjectUtils.getClass((java.lang.Appendable) writer20);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(writer20);
        org.junit.Assert.assertNotNull(appendableClass21);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test513");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder7.appendPadding((int) (byte) 1, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = new org.apache.commons.lang3.text.StrBuilder("");
        int int61 = strBuilder59.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder59.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer66 = strBuilder65.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher67 = null;
        int int69 = strBuilder65.lastIndexOf(strMatcher67, (int) (byte) 100);
        java.lang.String str71 = strBuilder65.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder74 = strBuilder65.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder59.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder80 = strBuilder59.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder84 = strBuilder80.appendln("7c49936", 1, (int) (byte) 1);
        boolean boolean85 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) strBuilder7, (java.lang.Object) strBuilder80);
        boolean boolean86 = strBuilder7.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder87 = strBuilder7.appendNull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder57);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + (-1) + "'", int61 == (-1));
        org.junit.Assert.assertNotNull(strBuilder63);
        org.junit.Assert.assertNotNull(stringBuffer66);
        org.junit.Assert.assertEquals(stringBuffer66.toString(), "");
        org.junit.Assert.assertTrue("'" + int69 + "' != '" + (-1) + "'", int69 == (-1));
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertNotNull(strBuilder74);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertNotNull(strBuilder80);
        org.junit.Assert.assertNotNull(strBuilder84);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertNotNull(strBuilder87);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test514");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        int int57 = strBuilder54.lastIndexOf('4', 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder61 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer62 = strBuilder61.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher63 = null;
        int int65 = strBuilder61.lastIndexOf(strMatcher63, (int) (byte) 100);
        java.lang.String str67 = strBuilder61.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder61.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder70.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder70.clear();
        char[] charArray73 = strBuilder70.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder75 = new org.apache.commons.lang3.text.StrBuilder("");
        int int77 = strBuilder75.lastIndexOf(' ');
        java.util.stream.IntStream intStream78 = strBuilder75.codePoints();
        int int81 = strBuilder75.lastIndexOf('a', (int) (short) 100);
        boolean boolean83 = strBuilder75.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder85 = strBuilder75.deleteAll('a');
        java.lang.Object[] objArray87 = new java.lang.Object[] {};
        boolean boolean88 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray87);
        org.apache.commons.lang3.text.StrBuilder strBuilder89 = strBuilder75.append("0aaaaaaaaachi!", objArray87);
        org.apache.commons.lang3.text.StrBuilder strBuilder91 = strBuilder89.setLength((int) (byte) 10);
        char[] charArray94 = strBuilder91.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder95 = strBuilder70.appendln(charArray94);
        // The following exception was thrown during execution in test generation
        try {
            strBuilder54.getChars(9, 2, charArray94, 129555140);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: end < start");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer62);
        org.junit.Assert.assertEquals(stringBuffer62.toString(), "");
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + (-1) + "'", int65 == (-1));
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "" + "'", str67, "");
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertNotNull(strBuilder71);
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertNotNull(charArray73);
        org.junit.Assert.assertArrayEquals(charArray73, new char[] {});
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + (-1) + "'", int77 == (-1));
        org.junit.Assert.assertNotNull(intStream78);
        org.junit.Assert.assertTrue("'" + int81 + "' != '" + (-1) + "'", int81 == (-1));
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertNotNull(strBuilder85);
        org.junit.Assert.assertNotNull(objArray87);
        org.junit.Assert.assertArrayEquals(objArray87, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
        org.junit.Assert.assertNotNull(strBuilder89);
        org.junit.Assert.assertNotNull(strBuilder91);
        org.junit.Assert.assertNotNull(charArray94);
        org.junit.Assert.assertArrayEquals(charArray94, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder95);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test515");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append(strBuilder12);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test516");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.appendFixedWidthPadRight((-62), (int) (byte) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder19.minimizeCapacity();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder20);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test517");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.append('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str14 = strBuilder11.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer17 = strBuilder16.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.appendln(stringBuffer17);
        java.util.function.Supplier<java.lang.String> strSupplier19 = null;
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer17, strSupplier19);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder9.append(stringBuffer17, (int) ' ', (-62));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(stringBuffer17);
        org.junit.Assert.assertEquals(stringBuffer17.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test518");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.CONST(true);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test519");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.reflect.Type>[] typeSupplierArray2 = (java.util.function.Supplier<java.lang.reflect.Type>[]) supplierArray1;
        java.lang.reflect.Type type3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(typeSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(typeSupplierArray2);
        org.junit.Assert.assertArrayEquals(typeSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(type3);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test520");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.appendSeparator(' ', 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder11.replaceAll("32b5b8c5", "62c04d04");
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder17.appendSeparator("de8e992e", (int) (byte) 0);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder20);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test521");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append("hi!");
        int int16 = strBuilder15.capacity();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 32 + "'", int16 == 32);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test522");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.Cloneable[] cloneableArray8 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.appendAll(cloneableArray8);
        int int10 = strBuilder9.capacity();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 5 + "'", int10 == 5);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test523");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        int int13 = strBuilder1.lastIndexOf('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        int int21 = strBuilder15.lastIndexOf('a', (int) (short) 100);
        boolean boolean23 = strBuilder15.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder15.append("2599334");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder1.appendFixedWidthPadLeft((java.lang.Object) strBuilder15, 10, '#');
        // The following exception was thrown during execution in test generation
        try {
            char char32 = strBuilder1.charAt((int) (short) 97);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test524");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        java.util.function.Supplier<java.lang.String> strSupplier9 = null;
        java.lang.String str10 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer7, strSupplier9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer13 = strBuilder12.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder12.lastIndexOf(strMatcher14, (int) (byte) 100);
        java.lang.String str18 = strBuilder12.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder12.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder21.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder21.clear();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer7, (java.lang.Object) strBuilder21);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder21.appendNewLine();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        int int29 = strBuilder27.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder27.setNewLineText("hi!");
        int int33 = strBuilder27.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder27.insert((int) (byte) 0, (long) (byte) 10);
        org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Appendable) strBuilder25, (java.lang.Object) (byte) 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(stringBuffer13);
        org.junit.Assert.assertEquals(stringBuffer13.toString(), "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(strBuilder36);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test525");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        int int14 = strBuilder10.indexOf('a', 0);
        boolean boolean15 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) int14);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test526");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        int int14 = strBuilder12.lastIndexOf(' ');
        java.util.stream.IntStream intStream15 = strBuilder12.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder25 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder20.append(stringBuilder25, (int) (short) 0, (int) (short) 0);
        boolean boolean29 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder28);
        strBuilder12.appendTo((java.lang.Appendable) strBuilder28);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder12.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder12.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder12.setNewLineText("158600f");
        boolean boolean38 = strBuilder1.equals((java.lang.Object) strBuilder12);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder12.append((float) 8);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(intStream15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(strBuilder40);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test527");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder6.appendNull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test528");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str22 = strBuilder19.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer25 = strBuilder24.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.appendln(stringBuffer25);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder17.append(stringBuffer25, (int) (short) 0, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuffer stringBuffer30 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(stringBuffer25);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: object");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(stringBuffer25);
        org.junit.Assert.assertEquals(stringBuffer25.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test529");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        boolean boolean14 = strBuilder11.isNotEmpty();
        boolean boolean16 = strBuilder11.startsWith("27c757e9");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("7c49936");
        boolean boolean19 = strBuilder18.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder18.appendFixedWidthPadRight((-1), 4, '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        int int27 = strBuilder25.lastIndexOf(' ');
        java.util.stream.IntStream intStream28 = strBuilder25.codePoints();
        int int31 = strBuilder25.lastIndexOf('a', (int) (short) 100);
        boolean boolean33 = strBuilder25.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder25.deleteAll('a');
        java.lang.Object[] objArray37 = new java.lang.Object[] {};
        boolean boolean38 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray37);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder25.append("0aaaaaaaaachi!", objArray37);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder39.setLength((int) (byte) 10);
        char[] charArray44 = strBuilder41.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder23.append(charArray44);
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder11.appendln(charArray44);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertNotNull(intStream28);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(objArray37);
        org.junit.Assert.assertArrayEquals(objArray37, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(charArray44);
        org.junit.Assert.assertArrayEquals(charArray44, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder46);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test530");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        boolean boolean14 = strBuilder10.isNotEmpty();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test531");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        java.time.Duration duration11 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) strBuilder1, duration11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test532");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        int int8 = strBuilder6.indexOf(' ');
        java.lang.CharSequence charSequence9 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder6.append(charSequence9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.ensureCapacity(0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test533");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.appendln((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder15.replaceFirst("0.0\r\nclass [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;", "48f2458c");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test534");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.deleteAll('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.appendln('4');
        java.lang.CharSequence charSequence13 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder12.append(charSequence13, 0, (int) (short) 52);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder18.setNewLineText("hi!");
        boolean boolean24 = strBuilder18.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder18.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder27.insert((int) (byte) 0, "hi!");
        boolean boolean32 = strBuilder30.contains('a');
        boolean boolean33 = strBuilder30.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        int int37 = strBuilder35.lastIndexOf(' ');
        java.util.stream.IntStream intStream38 = strBuilder35.codePoints();
        int int41 = strBuilder35.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder35.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder35.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = new org.apache.commons.lang3.text.StrBuilder("");
        int int49 = strBuilder47.lastIndexOf(' ');
        java.util.stream.IntStream intStream50 = strBuilder47.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder47.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder47.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher54 = null;
        boolean boolean55 = strBuilder53.contains(strMatcher54);
        java.lang.StringBuilder stringBuilder56 = strBuilder53.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder35.appendln(stringBuilder56);
        java.lang.String str58 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder56);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder30.append(stringBuilder56);
        org.apache.commons.lang3.text.StrBuilder strBuilder61 = new org.apache.commons.lang3.text.StrBuilder("");
        int int63 = strBuilder61.lastIndexOf(' ');
        java.util.stream.IntStream intStream64 = strBuilder61.codePoints();
        int int67 = strBuilder61.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder61.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder61.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder73 = new org.apache.commons.lang3.text.StrBuilder("");
        int int75 = strBuilder73.lastIndexOf(' ');
        java.util.stream.IntStream intStream76 = strBuilder73.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder73.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder79 = strBuilder73.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher80 = null;
        boolean boolean81 = strBuilder79.contains(strMatcher80);
        java.lang.StringBuilder stringBuilder82 = strBuilder79.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder83 = strBuilder61.appendln(stringBuilder82);
        java.lang.String str84 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder82);
        org.apache.commons.lang3.text.StrBuilder strBuilder85 = strBuilder30.append(stringBuilder82);
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder12.appendln((java.lang.Object) stringBuilder82);
        org.apache.commons.lang3.text.StrBuilder strBuilder87 = strBuilder12.clear();
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(intStream38);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertNotNull(intStream50);
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(stringBuilder56);
        org.junit.Assert.assertEquals(stringBuilder56.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder57);
// flaky "3) test534(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str58 + "' != '" + "48c2e2c0" + "'", str58, "48c2e2c0");
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + (-1) + "'", int63 == (-1));
        org.junit.Assert.assertNotNull(intStream64);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + (-1) + "'", int67 == (-1));
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertNotNull(strBuilder71);
        org.junit.Assert.assertTrue("'" + int75 + "' != '" + (-1) + "'", int75 == (-1));
        org.junit.Assert.assertNotNull(intStream76);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertNotNull(strBuilder79);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(stringBuilder82);
        org.junit.Assert.assertEquals(stringBuilder82.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder83);
// flaky "1) test534(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str84 + "' != '" + "3d41c3fa" + "'", str84, "3d41c3fa");
        org.junit.Assert.assertNotNull(strBuilder85);
        org.junit.Assert.assertNotNull(strBuilder86);
        org.junit.Assert.assertNotNull(strBuilder87);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test535");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = new org.apache.commons.lang3.ObjectUtils();
        org.apache.commons.lang3.ObjectUtils objectUtils1 = new org.apache.commons.lang3.ObjectUtils();
        org.apache.commons.lang3.ObjectUtils objectUtils2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtils1);
        org.apache.commons.lang3.ObjectUtils objectUtils3 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(objectUtils0, objectUtils1);
        org.apache.commons.lang3.ObjectUtils objectUtils4 = new org.apache.commons.lang3.ObjectUtils();
        org.apache.commons.lang3.ObjectUtils objectUtils5 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtils4);
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray6 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils3, objectUtils4 };
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray8 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtilsArray6, "210c977c");
        org.junit.Assert.assertNotNull(objectUtils2);
        org.junit.Assert.assertNotNull(objectUtils3);
        org.junit.Assert.assertNotNull(objectUtils5);
        org.junit.Assert.assertNotNull(objectUtilsArray6);
        org.junit.Assert.assertNotNull(objectUtilsArray8);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test536");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(5);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 5 + "'", int1 == 5);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test537");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer22 = strBuilder21.toStringBuffer();
        char[] charArray29 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder21.appendln(charArray29);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        int int34 = strBuilder32.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder32.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder36.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder36.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder41.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder41, (java.lang.Object) (short) 0);
        java.lang.String str46 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder41);
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder41.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder39.appendln(strBuilder41);
        char[] charArray56 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray57 = strBuilder41.getChars(charArray56);
        char[] charArray58 = strBuilder21.getChars(charArray56);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder61 = strBuilder17.append(charArray58, 1035641002, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid startIndex: 1035641002");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(stringBuffer22);
        org.junit.Assert.assertEquals(stringBuffer22.toString(), "");
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder43);
// flaky "4) test537(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str46 + "' != '" + "7c49936" + "'", str46, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder49);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(charArray56);
        org.junit.Assert.assertArrayEquals(charArray56, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray57);
// flaky "2) test537(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray57, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(charArray58);
        org.junit.Assert.assertArrayEquals(charArray58, new char[] { '#', '#', '4', 'a', 'a', '4', '\r', '\n' });
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test538");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.replaceAll(strMatcher10, "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder15.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        int int25 = strBuilder23.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder28 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder23.append(stringBuilder28, (int) (short) 0, (int) (short) 0);
        boolean boolean32 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder31);
        strBuilder15.appendTo((java.lang.Appendable) strBuilder31);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder12.insert((int) 'a', (java.lang.Object) strBuilder15);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "5) test538(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test539");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder12, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer19 = strBuilder12.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer19, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder1.appendFixedWidthPadRight((int) (byte) 10, (-1), 'a');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strTokenizer19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder28);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test540");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.deleteAll('#');
        boolean boolean11 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test541");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder7.setNullText("47f3a974");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder7.deleteCharAt((int) (short) 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.appendFixedWidthPadLeft(1367086592, (int) 'a', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder18.ensureCapacity(48);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder20);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test542");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = new org.apache.commons.lang3.ObjectUtils();
        org.apache.commons.lang3.ObjectUtils objectUtils1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtils0);
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) objectUtils0);
        org.junit.Assert.assertNotNull(objectUtils1);
// flaky "6) test542(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "2db529cb" + "'", str2, "2db529cb");
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test543");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        int int24 = strBuilder17.size();
        java.lang.String str25 = strBuilder17.build();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer28 = strBuilder27.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher29 = null;
        int int31 = strBuilder27.lastIndexOf(strMatcher29, (int) (byte) 100);
        java.lang.String str33 = strBuilder27.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder27.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder36.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder36.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder36.appendNull();
        org.apache.commons.lang3.text.StrMatcher strMatcher40 = null;
        int int42 = strBuilder36.indexOf(strMatcher40, (int) ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder17.append((java.lang.CharSequence) strBuilder36);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(stringBuffer28);
        org.junit.Assert.assertEquals(stringBuffer28.toString(), "");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertNotNull(strBuilder43);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test544");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.setLength((int) (byte) 35);
        int int22 = strBuilder1.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.deleteAll('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        char[] charArray34 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendln(charArray34);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = new org.apache.commons.lang3.text.StrBuilder("");
        int int39 = strBuilder37.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder37.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder41.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder41.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder46.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder46, (java.lang.Object) (short) 0);
        java.lang.String str51 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder46);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder46.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder44.appendln(strBuilder46);
        char[] charArray61 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray62 = strBuilder46.getChars(charArray61);
        char[] charArray63 = strBuilder26.getChars(charArray61);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder66 = strBuilder24.appendln(charArray61, 129555140, 129555140);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid startIndex: 129555140");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 35 + "'", int22 == 35);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder48);
// flaky "7) test544(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str51 + "' != '" + "7c49936" + "'", str51, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertNotNull(charArray61);
        org.junit.Assert.assertArrayEquals(charArray61, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray62);
// flaky "3) test544(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray62, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(charArray63);
        org.junit.Assert.assertArrayEquals(charArray63, new char[] { '#', '#', '4', 'a', 'a', '4', '\r', '\n' });
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test545");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        boolean boolean15 = strBuilder13.endsWith("7c49936");
        boolean boolean17 = strBuilder13.contains('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.append(9);
        java.lang.String str21 = strBuilder19.substring(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder23.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder23, (java.lang.Object) (short) 0);
        java.lang.String str28 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder23);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder23.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str36 = strBuilder33.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer39 = strBuilder38.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder33.appendln(stringBuffer39);
        java.util.function.Supplier<java.lang.String> strSupplier41 = null;
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer39, strSupplier41);
        java.util.stream.IntStream intStream43 = stringBuffer39.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder31.appendln(stringBuffer39);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder19.append(stringBuffer39, (-1146045213), (int) (byte) 97);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!9" + "'", str21, "hi!9");
        org.junit.Assert.assertNotNull(strBuilder25);
// flaky "8) test545(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str28 + "' != '" + "7c49936" + "'", str28, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(stringBuffer39);
        org.junit.Assert.assertEquals(stringBuffer39.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "" + "'", str42, "");
        org.junit.Assert.assertNotNull(intStream43);
        org.junit.Assert.assertNotNull(strBuilder44);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test546");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (short) 10);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 10 + "'", byte1 == (byte) 10);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test547");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.util.stream.IntStream intStream10 = strBuilder1.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.append("");
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "9) test547(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(intStream10);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test548");
        java.lang.Object obj0 = null;
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString(obj0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test549");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        java.lang.String str20 = strBuilder1.getNullText();
        boolean boolean21 = strBuilder1.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.reverse();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(strBuilder22);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test550");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder6.replaceFirst("20", "32b5b8c5");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test551");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        java.lang.String str8 = strBuilder5.leftString((int) (byte) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder5.appendFixedWidthPadLeft((int) (byte) 52, (-1427619041), 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test552");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder8.replaceFirst("hi!", "##4aa4\r\n");
        int int14 = strBuilder8.indexOf('a', (int) '#');
        java.nio.CharBuffer charBuffer15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder8.append(charBuffer15);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder16.appendln((long) 25);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test553");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.insert((-62), (long) (-44));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -62");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test554");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder9.appendFixedWidthPadLeft(32, (int) (short) -1, '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test555");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.io.Serializable serializable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(serializableSupplierArray3);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) serializableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(serializable6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test556");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder15.setNewLineText("hi!");
        boolean boolean21 = strBuilder15.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder15.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder24.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder25.setNewLineText("hi!");
        java.io.Reader reader28 = strBuilder25.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder25.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder13.append((java.lang.CharSequence) strBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder32.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer36 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder35.append(charBuffer36, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder35.setLength(0);
        boolean boolean42 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder13, (java.lang.Object) 0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder13.insert(50, 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 50");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(reader28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test557");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer24 = strBuilder23.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher25 = null;
        int int27 = strBuilder23.lastIndexOf(strMatcher25, (int) (byte) 100);
        java.lang.String str29 = strBuilder23.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder23.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder17.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        java.lang.String str36 = strBuilder17.getNullText();
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder38.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder38, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder38.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer45 = strBuilder38.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder38.appendln('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder17.append((java.lang.CharSequence) strBuilder38);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder38);
        org.apache.commons.lang3.text.StrMatcher strMatcher50 = null;
        int int52 = strBuilder38.lastIndexOf(strMatcher50, (int) (short) 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(stringBuffer24);
        org.junit.Assert.assertEquals(stringBuffer24.toString(), "");
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strTokenizer45);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + (-1) + "'", int52 == (-1));
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test558");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        int int7 = strBuilder1.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        java.util.stream.IntStream intStream12 = strBuilder9.codePoints();
        int int15 = strBuilder9.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder9.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder9.reverse();
        boolean boolean21 = strBuilder9.endsWith("");
        boolean boolean22 = strBuilder1.equalsIgnoreCase(strBuilder9);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        int int26 = strBuilder24.lastIndexOf(' ');
        java.util.stream.IntStream intStream27 = strBuilder24.codePoints();
        int int30 = strBuilder24.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder24.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder24.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = new org.apache.commons.lang3.text.StrBuilder("");
        int int38 = strBuilder36.lastIndexOf(' ');
        java.util.stream.IntStream intStream39 = strBuilder36.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder36.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder36.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher43 = null;
        boolean boolean44 = strBuilder42.contains(strMatcher43);
        java.lang.StringBuilder stringBuilder45 = strBuilder42.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder24.appendln(stringBuilder45);
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder45);
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = new org.apache.commons.lang3.text.StrBuilder("");
        int int51 = strBuilder49.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder49.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer56 = strBuilder55.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher57 = null;
        int int59 = strBuilder55.lastIndexOf(strMatcher57, (int) (byte) 100);
        java.lang.String str61 = strBuilder55.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder55.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder49.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder49.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder45, (java.lang.Object) strBuilder70);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder74 = strBuilder9.append(stringBuilder45, 100129473, 210414397);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(intStream12);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(intStream27);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + (-1) + "'", int38 == (-1));
        org.junit.Assert.assertNotNull(intStream39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(stringBuilder45);
        org.junit.Assert.assertNotNull(strBuilder46);
// flaky "10) test558(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str47 + "' != '" + "47954f55" + "'", str47, "47954f55");
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + (-1) + "'", int51 == (-1));
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(stringBuffer56);
        org.junit.Assert.assertEquals(stringBuffer56.toString(), "");
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "" + "'", str61, "");
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder70);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test559");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.replaceAll('4', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder12.setCharAt(10, ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher16 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.replaceFirst(strMatcher16, "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "11) test559(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test560");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.appendSeparator("##4aa4\r\n");
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test561");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.deleteFirst("a");
        org.apache.commons.lang3.text.StrMatcher strMatcher30 = null;
        int int31 = strBuilder29.lastIndexOf(strMatcher30);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test562");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.replaceAll("385d90ed", "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder18.appendSeparator('4', (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder16.append(strBuilder21);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder25.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder25, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder25.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder31.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = new org.apache.commons.lang3.text.StrBuilder("");
        int int39 = strBuilder37.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder37.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder41.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder41.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder46.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder46, (java.lang.Object) (short) 0);
        java.lang.String str51 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder46);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder46.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder44.appendln(strBuilder46);
        char[] charArray61 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray62 = strBuilder46.getChars(charArray61);
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder34.insert((int) (byte) 4, charArray62, 8, 0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder21.insert(0, charArray62, (int) ' ', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid offset: 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder48);
// flaky "12) test562(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str51 + "' != '" + "7c49936" + "'", str51, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertNotNull(charArray61);
        org.junit.Assert.assertArrayEquals(charArray61, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray62);
// flaky "4) test562(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray62, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(strBuilder65);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test563");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.replaceAll("62c04d04", "356e50d");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder21);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test564");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        java.nio.CharBuffer charBuffer14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.append(charBuffer14, (int) (short) 100, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder17.minimizeCapacity();
        java.lang.String str19 = strBuilder18.getNewLineText();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test565");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        int int13 = strBuilder1.lastIndexOf('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.appendSeparator("0", "a");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder16.insert((int) (short) 10, '#');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(strBuilder16);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test566");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (-1443775500));
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + (-1.4437755E9f) + "'", float1 == (-1.4437755E9f));
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test567");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("7c49936");
        boolean boolean2 = strBuilder1.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendFixedWidthPadRight((-1), 4, '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln("309499cd");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test568");
        long long1 = org.apache.commons.lang3.ObjectUtils.CONST((long) (byte) 100);
        org.junit.Assert.assertTrue("'" + long1 + "' != '" + 100L + "'", long1 == 100L);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test569");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        java.lang.String str12 = strBuilder11.getNullText();
        java.lang.Class<?> wildcardClass13 = strBuilder11.getClass();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test570");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str14 = strBuilder11.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer17 = strBuilder16.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.appendln(stringBuffer17);
        java.util.function.Supplier<java.lang.String> strSupplier19 = null;
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer17, strSupplier19);
        java.util.stream.IntStream intStream21 = stringBuffer17.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder9.appendln(stringBuffer17);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.append((long) 3);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "13) test570(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(stringBuffer17);
        org.junit.Assert.assertEquals(stringBuffer17.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test571");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.appendSeparator('a', (int) 'a');
        char[] charArray23 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder19.appendln(charArray23);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.deleteFirst("32b5b8c5");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "14) test571(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test572");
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
        java.util.function.Supplier[][] supplierArray13 = new java.util.function.Supplier[4][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray14 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray13;
        serializableSupplierArray14[0] = serializableSupplierArray2;
        serializableSupplierArray14[1] = supplierArray4;
        serializableSupplierArray14[2] = supplierArray7;
        serializableSupplierArray14[3] = serializableSupplierArray11;
        java.util.function.Supplier[] supplierArray24 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray25 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray24;
        java.util.function.Supplier[][] supplierArray27 = new java.util.function.Supplier[1][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray28 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray27;
        serializableSupplierArray28[0] = serializableSupplierArray25;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray31 = org.apache.commons.lang3.ObjectUtils.firstNonNull(serializableSupplierArray28);
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray32 = org.apache.commons.lang3.ObjectUtils.getIfNull(serializableSupplierArray14, serializableSupplierArray28);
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
        org.junit.Assert.assertNotNull(serializableSupplierArray14);
        org.junit.Assert.assertNotNull(supplierArray24);
        org.junit.Assert.assertArrayEquals(supplierArray24, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray25);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray25, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray27);
        org.junit.Assert.assertNotNull(serializableSupplierArray28);
        org.junit.Assert.assertNotNull(serializableSupplierArray31);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray31, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray32);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test573");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.replaceAll('4', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder9.deleteFirst("6fcbeb8e");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        int int18 = strBuilder16.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder16.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder16.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        int int26 = strBuilder24.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder24.setNewLineText("hi!");
        boolean boolean29 = strBuilder24.isEmpty();
        boolean boolean31 = strBuilder24.endsWith("0");
        int int34 = strBuilder24.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder24.append((float) (short) 1);
        boolean boolean37 = strBuilder22.equals((java.lang.Object) strBuilder24);
        int int39 = strBuilder22.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer42 = strBuilder41.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder22.appendln(stringBuffer42);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder43.setNewLineText("14a6e40d");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder9.append(strBuilder43, (int) (short) 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "15) test573(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer42);
        org.junit.Assert.assertEquals(stringBuffer42.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder45);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test574");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        java.lang.StringBuilder stringBuilder17 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer51 = strBuilder50.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher52 = null;
        int int54 = strBuilder50.lastIndexOf(strMatcher52, (int) (byte) 100);
        java.lang.String str56 = strBuilder50.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder50.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder44.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder44.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder40, (java.lang.Object) strBuilder65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        int int70 = strBuilder68.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder68.setNewLineText("hi!");
        boolean boolean74 = strBuilder68.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder68.appendSeparator('a', (int) (short) -1);
        int int79 = strBuilder68.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder68.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder83 = strBuilder68.toStringBuilder();
        java.lang.StringBuilder stringBuilder84 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder83);
        java.lang.StringBuilder[] stringBuilderArray85 = new java.lang.StringBuilder[] { stringBuilder16, stringBuilder40, stringBuilder84 };
        java.lang.StringBuilder stringBuilder86 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray85);
        java.lang.StringBuilder stringBuilder87 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBuilderArray85);
        boolean boolean88 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) stringBuilderArray85);
        int int89 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) stringBuilderArray85);
        java.lang.StringBuilder stringBuilder90 = org.apache.commons.lang3.ObjectUtils.mode(stringBuilderArray85);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder17);
        org.junit.Assert.assertEquals(stringBuilder17.toString(), "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "16) test574(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "72c97d87" + "'", str42, "72c97d87");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(stringBuffer51);
        org.junit.Assert.assertEquals(stringBuffer51.toString(), "");
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + (-1) + "'", int79 == (-1));
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(stringBuilder83);
        org.junit.Assert.assertEquals(stringBuilder83.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder84);
        org.junit.Assert.assertEquals(stringBuilder84.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilderArray85);
        org.junit.Assert.assertNotNull(stringBuilder86);
        org.junit.Assert.assertEquals(stringBuilder86.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder87);
        org.junit.Assert.assertEquals(stringBuilder87.toString(), "");
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
// flaky "5) test574(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertTrue("'" + int89 + "' != '" + 759628859 + "'", int89 == 759628859);
        org.junit.Assert.assertNull(stringBuilder90);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test575");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        java.lang.StringBuilder stringBuilder17 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer51 = strBuilder50.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher52 = null;
        int int54 = strBuilder50.lastIndexOf(strMatcher52, (int) (byte) 100);
        java.lang.String str56 = strBuilder50.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder50.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder44.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder44.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder40, (java.lang.Object) strBuilder65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        int int70 = strBuilder68.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder68.setNewLineText("hi!");
        boolean boolean74 = strBuilder68.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder68.appendSeparator('a', (int) (short) -1);
        int int79 = strBuilder68.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder68.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder83 = strBuilder68.toStringBuilder();
        java.lang.StringBuilder stringBuilder84 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder83);
        java.lang.StringBuilder[] stringBuilderArray85 = new java.lang.StringBuilder[] { stringBuilder16, stringBuilder40, stringBuilder84 };
        java.lang.StringBuilder stringBuilder86 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray85);
        java.lang.StringBuilder stringBuilder87 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBuilderArray85);
        boolean boolean88 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) stringBuilderArray85);
        boolean boolean89 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) stringBuilderArray85);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder17);
        org.junit.Assert.assertEquals(stringBuilder17.toString(), "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "17) test575(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "29db4f21" + "'", str42, "29db4f21");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(stringBuffer51);
        org.junit.Assert.assertEquals(stringBuffer51.toString(), "");
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + (-1) + "'", int79 == (-1));
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(stringBuilder83);
        org.junit.Assert.assertEquals(stringBuilder83.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder84);
        org.junit.Assert.assertEquals(stringBuilder84.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilderArray85);
        org.junit.Assert.assertNotNull(stringBuilder86);
        org.junit.Assert.assertEquals(stringBuilder86.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder87);
        org.junit.Assert.assertEquals(stringBuilder87.toString(), "");
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + true + "'", boolean89 == true);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test576");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        java.nio.CharBuffer charBuffer14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.append(charBuffer14, (int) (short) 100, 10);
        java.lang.String str18 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.clear();
        // The following exception was thrown during execution in test generation
        try {
            char char21 = strBuilder19.charAt((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "false" + "'", str18, "false");
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test577");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder8.replaceFirst("hi!", "##4aa4\r\n");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder8.appendln("356e50d", (int) (byte) 0, (int) (short) 97);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: length must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test578");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendSeparator("879904f", "20");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.insert((int) '4', '#');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test579");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.lang.String str10 = strBuilder1.toString();
        char[] charArray11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendln(charArray11, 4, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder14.replaceFirst("1d083d45", "385d90ed");
        java.lang.Class<?> wildcardClass18 = strBuilder17.getClass();
        java.lang.String str19 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "18) test579(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(wildcardClass18);
// flaky "6) test579(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str19 + "' != '" + "26c1f38f" + "'", str19, "26c1f38f");
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test580");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        boolean boolean21 = strBuilder19.contains(strMatcher20);
        java.lang.StringBuilder stringBuilder22 = strBuilder19.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder1.appendln(stringBuilder22);
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer33 = strBuilder32.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        int int36 = strBuilder32.lastIndexOf(strMatcher34, (int) (byte) 100);
        java.lang.String str38 = strBuilder32.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder26.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder26.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder22, (java.lang.Object) strBuilder47);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder47.append((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder50.replaceAll('a', '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(stringBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
// flaky "19) test580(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str24 + "' != '" + "233975b2" + "'", str24, "233975b2");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(stringBuffer33);
        org.junit.Assert.assertEquals(stringBuffer33.toString(), "");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder53);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test581");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher22 = null;
        int int23 = strBuilder17.lastIndexOf(strMatcher22);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder17.deleteAll("");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder25);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test582");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.setLength(32);
        char[] charArray17 = new char[] { '4', ' ', 'a', '4' };
        char[] charArray18 = strBuilder12.getChars(charArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder12.appendFixedWidthPadRight((-62), 2, '#');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', '4' });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertNotNull(strBuilder22);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test583");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        boolean boolean9 = strBuilder8.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder8.appendFixedWidthPadLeft((int) (short) 100, (int) (byte) -1, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder13.lastIndexOf(strMatcher14, (int) '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.append(10.0f);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        java.util.stream.IntStream intStream23 = strBuilder20.codePoints();
        java.io.Closeable[] closeableArray24 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder20.appendAll(closeableArray24);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder18.appendWithSeparators((java.lang.Object[]) closeableArray24, "32b5b8c5");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder18.appendSeparator('a', '#');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(intStream23);
        org.junit.Assert.assertNotNull(closeableArray24);
        org.junit.Assert.assertArrayEquals(closeableArray24, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test584");
        java.io.Writer[] writerArray0 = new java.io.Writer[] {};
        java.io.Writer writer1 = org.apache.commons.lang3.ObjectUtils.mode(writerArray0);
        org.junit.Assert.assertNotNull(writerArray0);
        org.junit.Assert.assertArrayEquals(writerArray0, new java.io.Writer[] {});
        org.junit.Assert.assertNull(writer1);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test585");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        boolean boolean56 = strBuilder7.contains(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder7.appendln('4');
        java.util.stream.IntStream intStream59 = strBuilder58.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder61 = strBuilder58.appendSeparator("993b122");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertNotNull(intStream59);
        org.junit.Assert.assertNotNull(strBuilder61);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test586");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = new org.apache.commons.lang3.text.StrBuilder("");
        int int10 = strBuilder8.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer15 = strBuilder14.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher16 = null;
        int int18 = strBuilder14.lastIndexOf(strMatcher16, (int) (byte) 100);
        java.lang.String str20 = strBuilder14.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder8.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder8.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder8.replaceFirst("hi!", "");
        char[] charArray33 = strBuilder8.toCharArray();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder1.appendln(charArray33, 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid length: 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(stringBuffer15);
        org.junit.Assert.assertEquals(stringBuffer15.toString(), "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(charArray33);
        org.junit.Assert.assertArrayEquals(charArray33, new char[] { '0', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a' });
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test587");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.deleteFirst("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder31.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder31, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder37.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder37.setNullText("47f3a974");
        int int43 = strBuilder42.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder27.append((java.lang.Object) int43);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 25 + "'", int43 == 25);
        org.junit.Assert.assertNotNull(strBuilder44);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test588");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder((int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendln(strBuilder15, 1367086592, (int) (short) 52);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test589");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.median(strArray4);
        int int7 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        java.lang.String[] strArray8 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100129473 + "'", int7 == 100129473);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "hi!", "", "" });
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test590");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        int int13 = strBuilder1.lastIndexOf('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.appendSeparator("0", "a");
        java.lang.String str17 = strBuilder16.toString();
        java.lang.String str19 = strBuilder16.rightString((int) '#');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a" + "'", str17, "a");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "a" + "'", str19, "a");
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test591");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[][] supplierArray4 = new java.util.function.Supplier[1][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[][]) supplierArray4;
        serializableSupplierArray5[0] = serializableSupplierArray2;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray8 = org.apache.commons.lang3.ObjectUtils.firstNonNull(serializableSupplierArray5);
        boolean boolean9 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) serializableSupplierArray5);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArray4);
        org.junit.Assert.assertNotNull(serializableSupplierArray5);
        org.junit.Assert.assertNotNull(serializableSupplierArray8);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray8, new java.util.function.Supplier[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test592");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.append("7f4a9a8b");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test593");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.setLength((int) (byte) 10);
        char[] charArray20 = strBuilder17.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder17.appendln((long) 370348775);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder22);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test594");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder13.setNullText("0");
        java.lang.String str16 = strBuilder13.getNewLineText();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test595");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder26.appendln(0L);
        java.lang.String str30 = strBuilder26.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "0hi!" + "'", str30, "0hi!");
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test596");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder17.replaceAll(strMatcher20, "47f3a974");
        char[] charArray25 = strBuilder17.toCharArray(0, (int) (short) 52);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder17.appendPadding(1367086592, '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1560794102");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '0', '.', '0', '\r', '\n' });
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test597");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrMatcher strMatcher5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.replaceAll(strMatcher5, "");
        org.apache.commons.lang3.text.StrMatcher strMatcher8 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceAll(strMatcher8, "2e0a35c0");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test598");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.lang.String str10 = strBuilder1.toString();
        char[] charArray11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendln(charArray11, 4, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder14.replaceFirst("1d083d45", "385d90ed");
        boolean boolean19 = strBuilder17.contains('#');
        int int21 = strBuilder17.lastIndexOf('#');
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "20) test598(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test599");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder15.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer22 = strBuilder21.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher23 = null;
        int int25 = strBuilder21.lastIndexOf(strMatcher23, (int) (byte) 100);
        java.lang.String str27 = strBuilder21.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder21.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder15.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder15.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder15.replaceFirst("hi!", "");
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder15.appendln((float) 4);
        boolean boolean42 = strBuilder1.equalsIgnoreCase(strBuilder41);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(stringBuffer22);
        org.junit.Assert.assertEquals(stringBuffer22.toString(), "");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test600");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder7.setNullText("47f3a974");
        int int14 = strBuilder12.indexOf("570dcda4");
        java.lang.String str15 = strBuilder12.getNewLineText();
        java.lang.String str18 = strBuilder12.midString((int) (byte) 97, 210414397);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test601");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        int int14 = strBuilder12.lastIndexOf(' ');
        java.util.stream.IntStream intStream15 = strBuilder12.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder25 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder20.append(stringBuilder25, (int) (short) 0, (int) (short) 0);
        boolean boolean29 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder28);
        strBuilder12.appendTo((java.lang.Appendable) strBuilder28);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder12.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder12.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder12.setNewLineText("158600f");
        boolean boolean38 = strBuilder1.equals((java.lang.Object) strBuilder12);
        java.io.Writer writer39 = strBuilder12.asWriter();
        java.io.Writer writer40 = org.apache.commons.lang3.ObjectUtils.CONST(writer39);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(intStream15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(writer39);
        org.junit.Assert.assertNotNull(writer40);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test602");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.deleteFirst("a");
        boolean boolean31 = strBuilder27.endsWith("71dfb06d");
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder27.appendln(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder27.trim();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test603");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append(true);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        java.util.stream.IntStream intStream20 = strBuilder17.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder17.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder17.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher24 = null;
        boolean boolean25 = strBuilder23.contains(strMatcher24);
        java.lang.StringBuilder stringBuilder26 = strBuilder23.toStringBuilder();
        java.util.function.Supplier<java.lang.String> strSupplier27 = null;
        java.lang.String str28 = org.apache.commons.lang3.ObjectUtils.toString(stringBuilder26, strSupplier27);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder10.appendln(stringBuilder26, (-44), 50);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(intStream20);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(stringBuilder26);
        org.junit.Assert.assertEquals(stringBuilder26.toString(), "0.0\r\n");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "0.0\r\n" + "'", str28, "0.0\r\n");
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test604");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder1.setNewLineText("158600f");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder26.insert((-1443775500), '#');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -1443775500");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test605");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("##4aa4\r\n");
        org.apache.commons.lang3.text.StrMatcher strMatcher2 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteAll(strMatcher2);
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.deleteFirst("de8e992e");
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder5);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test606");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder9.appendln("72cf0915");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.insert((int) '#', '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "21) test606(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test607");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder11.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.setNewLineText("2cbac8c8");
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test608");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.append(charBuffer15, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder14.setLength(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder20.trim();
        boolean boolean22 = strBuilder1.equalsIgnoreCase(strBuilder21);
        java.lang.String str23 = strBuilder21.getNewLineText();
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "22) test608(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test609");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.setNullText("309499cd");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test610");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.replaceAll(strMatcher14, "0aaaaaaaaa0.00aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder18.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder31 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder26.append(stringBuilder31, (int) (short) 0, (int) (short) 0);
        boolean boolean35 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder34);
        strBuilder18.appendTo((java.lang.Appendable) strBuilder34);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder18.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder18.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder18.setNewLineText("158600f");
        boolean boolean44 = strBuilder16.equals(strBuilder18);
        org.apache.commons.lang3.text.StrMatcher strMatcher45 = null;
        int int46 = strBuilder16.indexOf(strMatcher45);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = new org.apache.commons.lang3.text.StrBuilder("");
        int int50 = strBuilder48.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder48.setNewLineText("hi!");
        int int54 = strBuilder48.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder48.insert((int) (byte) 0, (long) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder16.append(strBuilder48, (-1), 5);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + (-1) + "'", int50 == (-1));
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertNotNull(strBuilder57);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test611");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder8.replaceFirst("hi!", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.minimizeCapacity();
        boolean boolean14 = strBuilder8.contains('a');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test612");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder6.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer11 = strBuilder10.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.append(stringBuffer11);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        int int25 = strBuilder14.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder14.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder29 = strBuilder14.toStringBuilder();
        java.lang.StringBuilder stringBuilder30 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder12.append(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder31.appendln((int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder31.appendln(' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(stringBuffer11);
        org.junit.Assert.assertEquals(stringBuffer11.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(stringBuilder29);
        org.junit.Assert.assertEquals(stringBuilder29.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder30);
        org.junit.Assert.assertEquals(stringBuilder30.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test613");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.reverse();
        boolean boolean15 = strBuilder14.isNotEmpty();
        int int16 = strBuilder14.size();
        org.apache.commons.lang3.text.StrMatcher strMatcher17 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder14.replaceFirst(strMatcher17, "572b9b4b");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.insert(759628859, (double) 370348775);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 759628859");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 3 + "'", int16 == 3);
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test614");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator("de8e992e", "59b28e4");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        int int12 = strBuilder10.lastIndexOf(' ');
        java.util.stream.IntStream intStream13 = strBuilder10.codePoints();
        int int16 = strBuilder10.lastIndexOf('a', (int) (short) 100);
        boolean boolean18 = strBuilder10.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder10.deleteAll('a');
        java.lang.Object[] objArray22 = new java.lang.Object[] {};
        boolean boolean23 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder10.append("0aaaaaaaaachi!", objArray22);
        boolean boolean25 = org.apache.commons.lang3.ObjectUtils.allNull(objArray22);
        int int26 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder7.append("3d41c3fa", objArray22);
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(intStream13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(objArray22);
        org.junit.Assert.assertArrayEquals(objArray22, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 1 + "'", int26 == 1);
        org.junit.Assert.assertNotNull(strBuilder27);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test615");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        java.lang.Class<org.apache.commons.lang3.builder.Builder<java.lang.String>> strBuilderClass12 = org.apache.commons.lang3.ObjectUtils.getClass((org.apache.commons.lang3.builder.Builder<java.lang.String>) strBuilder1);
        java.util.stream.IntStream intStream13 = strBuilder1.codePoints();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilderClass12);
        org.junit.Assert.assertNotNull(intStream13);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test616");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.ObjectUtils.allNull((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test617");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) (byte) 4);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 4 + "'", short1 == (short) 4);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test618");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder11.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder23.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder24.setNewLineText("hi!");
        java.io.Reader reader27 = strBuilder24.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder38.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder39.setNewLineText("hi!");
        java.io.Reader reader42 = strBuilder39.asReader();
        java.io.Reader reader43 = org.apache.commons.lang3.ObjectUtils.getIfNull(reader27, reader42);
        java.io.Reader reader44 = org.apache.commons.lang3.ObjectUtils.CONST(reader27);
        int int45 = strBuilder11.readFrom((java.lang.Readable) reader44);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(reader27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(reader42);
        org.junit.Assert.assertNotNull(reader43);
        org.junit.Assert.assertNotNull(reader44);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test619");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln('a');
        java.lang.String str12 = strBuilder1.substring((int) (short) 0);
        java.io.Writer writer13 = strBuilder1.asWriter();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder1.append("635d33d2", (int) (byte) 35, (-1146045213));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(writer13);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test620");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) (short) 97);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 97 + "'", short1 == (short) 97);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test621");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.replaceAll("7ba366bc", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        int int19 = strBuilder13.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder13.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder13.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder23.appendNull();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder11.appendln(strBuilder23, 210414397, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder24);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test622");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        int int24 = strBuilder17.size();
        char[] charArray25 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendln(charArray25);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test623");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder15.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder16.clear();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test624");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder17.appendSeparator(' ', 0);
        int int24 = strBuilder17.lastIndexOf("6c18bbf1");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder17.appendFixedWidthPadLeft((int) (byte) 52, (int) (byte) 32, '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test625");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("356e50d");
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test626");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.appendSeparator("hi!", (int) (short) 0);
        java.nio.CharBuffer charBuffer31 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder30.append(charBuffer31, 48, 210414397);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder34.replaceAll("2e0a35c0", "hi!9");
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder34.appendSeparator('a', 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder40.appendFixedWidthPadLeft(10, (-1146045213), '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "0aaaaaaaaachi!" + "'", str27, "0aaaaaaaaachi!");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(strBuilder44);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test627");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(1035641002);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1035641002 + "'", int1 == 1035641002);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test628");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.replaceFirst(strMatcher14, "2cbac8c8");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test629");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.replaceAll(strMatcher10, "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder12.appendFixedWidthPadLeft((int) '4', (int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher17 = null;
        int int19 = strBuilder12.lastIndexOf(strMatcher17, 2);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "23) test629(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test630");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.deleteAll('#');
        org.apache.commons.lang3.text.StrMatcher strMatcher11 = null;
        int int13 = strBuilder10.lastIndexOf(strMatcher11, 1367086592);
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test631");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        int int24 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder7.appendln(stringBuffer27);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder7.replaceFirst("ed870c0", "2a306fc");
        int int32 = strBuilder7.length();
        java.util.stream.IntStream intStream33 = strBuilder7.chars();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 3 + "'", int32 == 3);
        org.junit.Assert.assertNotNull(intStream33);
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test632");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str14 = strBuilder11.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer17 = strBuilder16.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.appendln(stringBuffer17);
        java.util.function.Supplier<java.lang.String> strSupplier19 = null;
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer17, strSupplier19);
        java.util.stream.IntStream intStream21 = stringBuffer17.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder9.appendln(stringBuffer17);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer33 = strBuilder32.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        int int36 = strBuilder32.lastIndexOf(strMatcher34, (int) (byte) 100);
        java.lang.String str38 = strBuilder32.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder26.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder26.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder47.appendln("7c49936", 1, (int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder24.append(strBuilder47, (int) (short) 0, 759628859);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: length must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "24) test632(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(stringBuffer17);
        org.junit.Assert.assertEquals(stringBuffer17.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(stringBuffer33);
        org.junit.Assert.assertEquals(stringBuffer33.toString(), "");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder51);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test633");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.startsWith("0hi!");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test634");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.replaceAll(strMatcher10, "hi!");
        java.lang.String[] strArray17 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str18 = org.apache.commons.lang3.ObjectUtils.min(strArray17);
        boolean boolean19 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder1.appendAll((java.io.Serializable[]) strArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder20.replaceFirst("20", "210c977c");
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "25) test634(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder23);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test635");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        boolean boolean15 = strBuilder13.contains('a');
        boolean boolean16 = strBuilder13.isNotEmpty();
        int int18 = strBuilder13.indexOf(' ');
        java.lang.String[] strArray23 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.min(strArray23);
        java.lang.Class<?> wildcardClass25 = strArray23.getClass();
        java.lang.String[] strArray30 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str31 = org.apache.commons.lang3.ObjectUtils.min(strArray30);
        java.lang.Class<?> wildcardClass32 = strArray30.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement34 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass32, "hi!");
        java.lang.String[] strArray39 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str40 = org.apache.commons.lang3.ObjectUtils.min(strArray39);
        java.lang.Class<?> wildcardClass41 = strArray39.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement43 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass41, "hi!");
        java.lang.String[] strArray48 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str49 = org.apache.commons.lang3.ObjectUtils.min(strArray48);
        java.lang.Class<?> wildcardClass50 = strArray48.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement52 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass50, "hi!");
        java.lang.String[] strArray57 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str58 = org.apache.commons.lang3.ObjectUtils.min(strArray57);
        java.lang.Class<?> wildcardClass59 = strArray57.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement61 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass59, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray62 = new java.lang.reflect.GenericDeclaration[] { wildcardClass25, wildcardClass32, wildcardClass41, wildcardClass50, wildcardClass59 };
        java.lang.reflect.GenericDeclaration genericDeclaration63 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray62);
        int int64 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) genericDeclarationArray62);
        java.lang.reflect.AnnotatedElement annotatedElement65 = org.apache.commons.lang3.ObjectUtils.mode((java.lang.reflect.AnnotatedElement[]) genericDeclarationArray62);
        java.lang.Object[] objArray66 = org.apache.commons.lang3.ObjectUtils.clone((java.lang.Object[]) genericDeclarationArray62);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder13.appendWithSeparators((java.lang.Object[]) genericDeclarationArray62, "0.0\r\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertNotNull(wildcardClass25);
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertNotNull(wildcardClass32);
        org.junit.Assert.assertNotNull(annotatedElement34);
        org.junit.Assert.assertNotNull(strArray39);
        org.junit.Assert.assertArrayEquals(strArray39, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
        org.junit.Assert.assertNotNull(wildcardClass41);
        org.junit.Assert.assertNotNull(annotatedElement43);
        org.junit.Assert.assertNotNull(strArray48);
        org.junit.Assert.assertArrayEquals(strArray48, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "" + "'", str49, "");
        org.junit.Assert.assertNotNull(wildcardClass50);
        org.junit.Assert.assertNotNull(annotatedElement52);
        org.junit.Assert.assertNotNull(strArray57);
        org.junit.Assert.assertArrayEquals(strArray57, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "" + "'", str58, "");
        org.junit.Assert.assertNotNull(wildcardClass59);
        org.junit.Assert.assertNotNull(annotatedElement61);
        org.junit.Assert.assertNotNull(genericDeclarationArray62);
        org.junit.Assert.assertNotNull(genericDeclaration63);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 129555140 + "'", int64 == 129555140);
        org.junit.Assert.assertNotNull(annotatedElement65);
        org.junit.Assert.assertNotNull(objArray66);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray66), "[class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray66), "[class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;, class [Ljava.lang.String;]");
        org.junit.Assert.assertNotNull(strBuilder68);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test636");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.replaceAll(strMatcher10, "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder12.appendFixedWidthPadLeft((int) '4', (int) (short) 10, 'a');
        java.lang.String str18 = strBuilder16.rightString((-1427619041));
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "26) test636(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test637");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder6.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer11 = strBuilder10.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.append(stringBuffer11);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        int int25 = strBuilder14.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder14.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder29 = strBuilder14.toStringBuilder();
        java.lang.StringBuilder stringBuilder30 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder12.append(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder31.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        int int37 = strBuilder35.lastIndexOf(' ');
        java.util.stream.IntStream intStream38 = strBuilder35.codePoints();
        int int41 = strBuilder35.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder35.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder35.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = new org.apache.commons.lang3.text.StrBuilder("");
        int int49 = strBuilder47.lastIndexOf(' ');
        java.util.stream.IntStream intStream50 = strBuilder47.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder47.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder47.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher54 = null;
        boolean boolean55 = strBuilder53.contains(strMatcher54);
        java.lang.StringBuilder stringBuilder56 = strBuilder53.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder35.appendln(stringBuilder56);
        java.lang.String str58 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder56);
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = new org.apache.commons.lang3.text.StrBuilder("");
        int int62 = strBuilder60.lastIndexOf(' ');
        java.util.stream.IntStream intStream63 = strBuilder60.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder60.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        int int70 = strBuilder68.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder68.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder73 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder76 = strBuilder68.append(stringBuilder73, (int) (short) 0, (int) (short) 0);
        boolean boolean77 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder76);
        strBuilder60.appendTo((java.lang.Appendable) strBuilder76);
        java.lang.StringBuilder stringBuilder79 = strBuilder76.toStringBuilder();
        int int80 = org.apache.commons.lang3.ObjectUtils.compare(stringBuilder56, stringBuilder79);
        org.apache.commons.lang3.text.StrBuilder strBuilder81 = strBuilder31.append((java.lang.Object) int80);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(stringBuffer11);
        org.junit.Assert.assertEquals(stringBuffer11.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(stringBuilder29);
        org.junit.Assert.assertEquals(stringBuilder29.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder30);
        org.junit.Assert.assertEquals(stringBuilder30.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(intStream38);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertNotNull(intStream50);
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(stringBuilder56);
        org.junit.Assert.assertEquals(stringBuilder56.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder57);
// flaky "27) test637(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str58 + "' != '" + "3239bf16" + "'", str58, "3239bf16");
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + (-1) + "'", int62 == (-1));
        org.junit.Assert.assertNotNull(intStream63);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertNotNull(strBuilder76);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertNotNull(stringBuilder79);
        org.junit.Assert.assertEquals(stringBuilder79.toString(), "0.0\r\n");
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertNotNull(strBuilder81);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test638");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strArray4);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) strArray4);
        int int9 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        boolean boolean10 = org.apache.commons.lang3.ObjectUtils.allNull((java.lang.Object[]) strArray4);
        java.lang.String str11 = org.apache.commons.lang3.ObjectUtils.firstNonNull(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100129473 + "'", int9 == 100129473);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test639");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        int int12 = strBuilder9.lastIndexOf(strMatcher10, (int) (byte) 97);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test640");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        char[] charArray25 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray26 = strBuilder10.getChars(charArray25);
        java.io.Reader reader27 = strBuilder10.asReader();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "28) test640(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray26);
// flaky "7) test640(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray26, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(reader27);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test641");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator("de8e992e", "59b28e4");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append("721600bd", 129555140, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder7);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test642");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        boolean boolean21 = strBuilder19.contains(strMatcher20);
        java.lang.StringBuilder stringBuilder22 = strBuilder19.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder1.appendln(stringBuilder22);
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer33 = strBuilder32.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        int int36 = strBuilder32.lastIndexOf(strMatcher34, (int) (byte) 100);
        java.lang.String str38 = strBuilder32.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder26.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder26.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder22, (java.lang.Object) strBuilder47);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder47.append((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder50.appendSeparator("0aaaaaaaaachi!", "7c49936");
        java.lang.Appendable appendable54 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.Appendable) strBuilder53);
        java.time.Duration duration55 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) appendable54, duration55);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(stringBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
// flaky "29) test642(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str24 + "' != '" + "5a8b370" + "'", str24, "5a8b370");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(stringBuffer33);
        org.junit.Assert.assertEquals(stringBuffer33.toString(), "");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(appendable54);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test643");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder5.appendFixedWidthPadRight(1, (int) (short) 1, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str14 = strBuilder11.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer17 = strBuilder16.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.appendln(stringBuffer17);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder20.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder11.appendln(strBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder11.replaceAll("385d90ed", "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder28.appendSeparator('4', (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder26.append(strBuilder31);
        boolean boolean33 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder5, (java.lang.Object) strBuilder32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(stringBuffer17);
        org.junit.Assert.assertEquals(stringBuffer17.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test644");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = new org.apache.commons.lang3.text.StrBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = new org.apache.commons.lang3.text.StrBuilder("");
        int int4 = strBuilder2.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder2.setNewLineText("hi!");
        boolean boolean8 = strBuilder2.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder2.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.insert((int) (byte) 0, "hi!");
        boolean boolean16 = strBuilder14.contains('a');
        boolean boolean17 = strBuilder14.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder14.append(stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder0.append(stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder44.append(35);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder46.append(true);
        java.lang.StringBuffer stringBuffer49 = strBuilder48.toStringBuffer();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertEquals(stringBuilder40.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "30) test644(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "48f90823" + "'", str42, "48f90823");
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(stringBuffer49);
        org.junit.Assert.assertEquals(stringBuffer49.toString(), "0.0\r\n35true");
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test645");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        java.lang.StringBuilder stringBuilder17 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer51 = strBuilder50.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher52 = null;
        int int54 = strBuilder50.lastIndexOf(strMatcher52, (int) (byte) 100);
        java.lang.String str56 = strBuilder50.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder50.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder44.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder44.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder40, (java.lang.Object) strBuilder65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        int int70 = strBuilder68.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder68.setNewLineText("hi!");
        boolean boolean74 = strBuilder68.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder68.appendSeparator('a', (int) (short) -1);
        int int79 = strBuilder68.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder68.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder83 = strBuilder68.toStringBuilder();
        java.lang.StringBuilder stringBuilder84 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder83);
        java.lang.StringBuilder[] stringBuilderArray85 = new java.lang.StringBuilder[] { stringBuilder16, stringBuilder40, stringBuilder84 };
        java.lang.StringBuilder stringBuilder86 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray85);
        java.lang.StringBuilder stringBuilder87 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBuilderArray85);
        java.lang.StringBuilder stringBuilder88 = org.apache.commons.lang3.ObjectUtils.max(stringBuilderArray85);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder17);
        org.junit.Assert.assertEquals(stringBuilder17.toString(), "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "31) test645(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "fd2defd" + "'", str42, "fd2defd");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(stringBuffer51);
        org.junit.Assert.assertEquals(stringBuffer51.toString(), "");
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + (-1) + "'", int79 == (-1));
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(stringBuilder83);
        org.junit.Assert.assertEquals(stringBuilder83.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder84);
        org.junit.Assert.assertEquals(stringBuilder84.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilderArray85);
        org.junit.Assert.assertNotNull(stringBuilder86);
        org.junit.Assert.assertEquals(stringBuilder86.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder87);
        org.junit.Assert.assertEquals(stringBuilder87.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder88);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test646");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = new org.apache.commons.lang3.text.StrBuilder("");
        int int10 = strBuilder8.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder12.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.appendPadding(35, '#');
        boolean boolean17 = strBuilder1.equals((java.lang.Object) strBuilder16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test647");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder17.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder17.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder22, (java.lang.Object) (short) 0);
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder22.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder20.appendln(strBuilder22);
        char[] charArray37 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray38 = strBuilder22.getChars(charArray37);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder10.insert((int) (byte) 4, charArray38, 8, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder10.appendln((long) (short) -1);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder24);
// flaky "32) test647(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str27 + "' != '" + "7c49936" + "'", str27, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(charArray37);
        org.junit.Assert.assertArrayEquals(charArray37, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray38);
// flaky "8) test647(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray38, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder43);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test648");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        boolean boolean56 = strBuilder7.contains(' ');
        int int58 = strBuilder7.lastIndexOf("5558adde");
        java.io.Reader reader59 = strBuilder7.asReader();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + (-1) + "'", int58 == (-1));
        org.junit.Assert.assertNotNull(reader59);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test649");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = new org.apache.commons.lang3.text.StrBuilder();
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder0);
// flaky "33) test649(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "717f6f1e" + "'", str1, "717f6f1e");
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test650");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(stringBuilder7);
        boolean boolean10 = strBuilder8.startsWith("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder8.appendSeparator("2fca6c19", "3239bf16");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test651");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        java.io.Reader reader14 = strBuilder11.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder11.appendln(35L);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        int int24 = strBuilder18.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder18.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder18.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = new org.apache.commons.lang3.text.StrBuilder("");
        int int32 = strBuilder30.lastIndexOf(' ');
        java.util.stream.IntStream intStream33 = strBuilder30.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder30.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder30.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher37 = null;
        boolean boolean38 = strBuilder36.contains(strMatcher37);
        java.lang.StringBuilder stringBuilder39 = strBuilder36.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder18.appendln(stringBuilder39);
        java.lang.String str41 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder39);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = new org.apache.commons.lang3.text.StrBuilder("");
        int int45 = strBuilder43.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder43.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer50 = strBuilder49.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher51 = null;
        int int53 = strBuilder49.lastIndexOf(strMatcher51, (int) (byte) 100);
        java.lang.String str55 = strBuilder49.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder49.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder61 = strBuilder43.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder43.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder39, (java.lang.Object) strBuilder64);
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder64.append((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder69 = new org.apache.commons.lang3.text.StrBuilder("");
        int int71 = strBuilder69.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder73 = strBuilder69.setNewLineText("hi!");
        boolean boolean75 = strBuilder69.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder69.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder79 = strBuilder78.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder81 = strBuilder79.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher82 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder84 = strBuilder81.replaceAll(strMatcher82, "0aaaaaaaaa0.00aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder87 = strBuilder64.appendFixedWidthPadLeft((java.lang.Object) strMatcher82, (-44), '4');
        boolean boolean88 = strBuilder11.equals((java.lang.Object) (-44));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(reader14);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(intStream33);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(stringBuilder39);
        org.junit.Assert.assertNotNull(strBuilder40);
// flaky "34) test651(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str41 + "' != '" + "2eee15e" + "'", str41, "2eee15e");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + (-1) + "'", int45 == (-1));
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(stringBuffer50);
        org.junit.Assert.assertEquals(stringBuffer50.toString(), "");
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + (-1) + "'", int53 == (-1));
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "" + "'", str55, "");
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertNotNull(strBuilder61);
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertTrue("'" + int71 + "' != '" + (-1) + "'", int71 == (-1));
        org.junit.Assert.assertNotNull(strBuilder73);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertNotNull(strBuilder79);
        org.junit.Assert.assertNotNull(strBuilder81);
        org.junit.Assert.assertNotNull(strBuilder84);
        org.junit.Assert.assertNotNull(strBuilder87);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test652");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder6 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.append(stringBuilder6, (int) (short) 0, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher13 = null;
        int int15 = strBuilder11.lastIndexOf(strMatcher13, (int) (byte) 100);
        java.lang.String str17 = strBuilder11.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder20.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder21.appendSeparator(' ', 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder21.appendSeparator(' ', '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder21.appendPadding(35, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher31 = null;
        int int32 = strBuilder30.lastIndexOf(strMatcher31);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder1.append(strBuilder30);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder30.trim();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test653");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder12, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer19 = strBuilder12.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer19, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder24.replaceFirst("6c18bbf1", "de8e992e");
        java.lang.String str28 = strBuilder27.getNullText();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strTokenizer19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNull(str28);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test654");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder26.appendln(0L);
        int int32 = strBuilder29.lastIndexOf(' ', 370348775);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test655");
        java.lang.Class<java.lang.String> strClass1 = org.apache.commons.lang3.ObjectUtils.getClass("false");
        java.lang.String[] strArray6 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.min(strArray6);
        java.lang.Class<?> wildcardClass8 = strArray6.getClass();
        java.lang.String[] strArray13 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str14 = org.apache.commons.lang3.ObjectUtils.min(strArray13);
        java.lang.Class<?> wildcardClass15 = strArray13.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement17 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass15, "hi!");
        java.lang.String[] strArray22 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.min(strArray22);
        java.lang.Class<?> wildcardClass24 = strArray22.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement26 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass24, "hi!");
        java.lang.String[] strArray31 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str32 = org.apache.commons.lang3.ObjectUtils.min(strArray31);
        java.lang.Class<?> wildcardClass33 = strArray31.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement35 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass33, "hi!");
        java.lang.String[] strArray40 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str41 = org.apache.commons.lang3.ObjectUtils.min(strArray40);
        java.lang.Class<?> wildcardClass42 = strArray40.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement44 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass42, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray45 = new java.lang.reflect.GenericDeclaration[] { wildcardClass8, wildcardClass15, wildcardClass24, wildcardClass33, wildcardClass42 };
        java.lang.reflect.GenericDeclaration genericDeclaration46 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray45);
        int int47 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) genericDeclarationArray45);
        java.lang.reflect.AnnotatedElement annotatedElement48 = org.apache.commons.lang3.ObjectUtils.mode((java.lang.reflect.AnnotatedElement[]) genericDeclarationArray45);
        java.lang.reflect.AnnotatedElement annotatedElement49 = org.apache.commons.lang3.ObjectUtils.getIfNull((java.lang.reflect.AnnotatedElement) strClass1, annotatedElement48);
        java.lang.String str50 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) annotatedElement48);
        org.junit.Assert.assertNotNull(strClass1);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(wildcardClass8);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardClass15);
        org.junit.Assert.assertNotNull(annotatedElement17);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertNotNull(wildcardClass24);
        org.junit.Assert.assertNotNull(annotatedElement26);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(wildcardClass33);
        org.junit.Assert.assertNotNull(annotatedElement35);
        org.junit.Assert.assertNotNull(strArray40);
        org.junit.Assert.assertArrayEquals(strArray40, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(wildcardClass42);
        org.junit.Assert.assertNotNull(annotatedElement44);
        org.junit.Assert.assertNotNull(genericDeclarationArray45);
        org.junit.Assert.assertNotNull(genericDeclaration46);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 129555140 + "'", int47 == 129555140);
        org.junit.Assert.assertNotNull(annotatedElement48);
        org.junit.Assert.assertNotNull(annotatedElement49);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test656");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder12, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer19 = strBuilder12.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer19, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.replaceFirst('4', ' ');
        boolean boolean25 = strBuilder1.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("0aaaaaaaaachi!");
        char[] charArray30 = strBuilder29.toCharArray();
        // The following exception was thrown during execution in test generation
        try {
            strBuilder1.getChars((-62), (-1146045213), charArray30, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -62");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strTokenizer19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(charArray30);
        org.junit.Assert.assertArrayEquals(charArray30, new char[] { '0', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'c', 'h', 'i', '!' });
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test657");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.ensureCapacity(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        char[] charArray19 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.appendln(charArray19);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder20.setLength(32);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        int int27 = strBuilder25.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder25.setNewLineText("hi!");
        boolean boolean31 = strBuilder25.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder25.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder34.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        int int42 = strBuilder37.lastIndexOf("0aaaaaaaaachi!", (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        boolean boolean50 = strBuilder44.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder44.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrMatcher strMatcher54 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder53.deleteFirst(strMatcher54);
        char[] charArray56 = strBuilder53.toCharArray();
        char[] charArray57 = strBuilder37.getChars(charArray56);
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder22.insert(9, charArray56);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder61 = strBuilder5.insert(5, charArray56, (int) (short) 35, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 5");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertNotNull(charArray56);
        org.junit.Assert.assertArrayEquals(charArray56, new char[] {});
        org.junit.Assert.assertNotNull(charArray57);
        org.junit.Assert.assertArrayEquals(charArray57, new char[] { 'h', 'i', '!' });
        org.junit.Assert.assertNotNull(strBuilder58);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test658");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) strBuilder17);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test659");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        boolean boolean9 = strBuilder8.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder8.appendFixedWidthPadLeft((int) (short) 100, (int) (byte) -1, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder13.lastIndexOf(strMatcher14, (int) '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.append(10.0f);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        java.util.stream.IntStream intStream23 = strBuilder20.codePoints();
        java.io.Closeable[] closeableArray24 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder20.appendAll(closeableArray24);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder18.appendWithSeparators((java.lang.Object[]) closeableArray24, "32b5b8c5");
        boolean boolean28 = strBuilder18.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder18.appendSeparator("\r\na", "1a02effb");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(intStream23);
        org.junit.Assert.assertNotNull(closeableArray24);
        org.junit.Assert.assertArrayEquals(closeableArray24, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(strBuilder31);
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test660");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray15 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str16 = org.apache.commons.lang3.ObjectUtils.min(strArray15);
        java.lang.Class<?> wildcardClass17 = strArray15.getClass();
        java.lang.String[] strArray22 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.min(strArray22);
        java.lang.Class<?> wildcardClass24 = strArray22.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement26 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass24, "hi!");
        java.lang.String[] strArray31 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str32 = org.apache.commons.lang3.ObjectUtils.min(strArray31);
        java.lang.Class<?> wildcardClass33 = strArray31.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement35 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass33, "hi!");
        java.lang.String[] strArray40 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str41 = org.apache.commons.lang3.ObjectUtils.min(strArray40);
        java.lang.Class<?> wildcardClass42 = strArray40.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement44 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass42, "hi!");
        java.lang.String[] strArray49 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str50 = org.apache.commons.lang3.ObjectUtils.min(strArray49);
        java.lang.Class<?> wildcardClass51 = strArray49.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement53 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass51, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray54 = new java.lang.reflect.GenericDeclaration[] { wildcardClass17, wildcardClass24, wildcardClass33, wildcardClass42, wildcardClass51 };
        java.lang.reflect.GenericDeclaration genericDeclaration55 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray54);
        int int56 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) genericDeclarationArray54);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder1.insert((int) (short) 97, (java.lang.Object) int56);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(wildcardClass17);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertNotNull(wildcardClass24);
        org.junit.Assert.assertNotNull(annotatedElement26);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(wildcardClass33);
        org.junit.Assert.assertNotNull(annotatedElement35);
        org.junit.Assert.assertNotNull(strArray40);
        org.junit.Assert.assertArrayEquals(strArray40, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(wildcardClass42);
        org.junit.Assert.assertNotNull(annotatedElement44);
        org.junit.Assert.assertNotNull(strArray49);
        org.junit.Assert.assertArrayEquals(strArray49, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertNotNull(wildcardClass51);
        org.junit.Assert.assertNotNull(annotatedElement53);
        org.junit.Assert.assertNotNull(genericDeclarationArray54);
        org.junit.Assert.assertNotNull(genericDeclaration55);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 129555140 + "'", int56 == 129555140);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test661");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.lang.String str10 = strBuilder1.toString();
        char[] charArray11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendln(charArray11, 4, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder14.replaceFirst("1d083d45", "385d90ed");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder14.setCharAt(370348775, 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 370348775");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "35) test661(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test662");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("7c49936");
        boolean boolean2 = strBuilder1.isNotEmpty();
        int int5 = strBuilder1.indexOf("3adcb204", (int) (byte) 4);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        int int9 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder7.appendSeparator("");
        org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Appendable) strBuilder1, (java.lang.Object) strBuilder7);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer15 = strBuilder14.toStringBuffer();
        char[] charArray22 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendln(charArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder25.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder25, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder25.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer32 = strBuilder25.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder14.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer32, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder14.replaceFirst('4', ' ');
        boolean boolean38 = strBuilder14.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder7.appendln(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(stringBuffer15);
        org.junit.Assert.assertEquals(stringBuffer15.toString(), "");
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strTokenizer32);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(strBuilder39);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test663");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendSeparator("0", 48);
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder1.appendSeparator("20", "6741cef7");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder1.setNewLineText("4f65161d");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
// flaky "36) test663(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str23 + "' != '" + "76c81a79" + "'", str23, "76c81a79");
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder28);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test664");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.appendln((int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test665");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        int int15 = strBuilder12.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder21.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder21.deleteFirst("");
        java.io.Writer writer25 = strBuilder21.asWriter();
        boolean boolean26 = strBuilder12.equals((java.lang.Object) writer25);
        org.apache.commons.lang3.text.StrMatcher strMatcher27 = null;
        int int29 = strBuilder12.indexOf(strMatcher27, 210414397);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(writer25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test666");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.setLength(32);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder14.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrMatcher strMatcher27 = null;
        boolean boolean28 = strBuilder14.contains(strMatcher27);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder12.append((java.lang.Object) strMatcher27);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(strBuilder29);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test667");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.lang.String str10 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) ' ');
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "37) test667(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "20" + "'", str10, "20");
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test668");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        boolean boolean14 = strBuilder11.isNotEmpty();
        boolean boolean16 = strBuilder11.startsWith("27c757e9");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.deleteFirst("0.0\r\nclass [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;7c49936class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test669");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        int int12 = strBuilder10.length();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test670");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder1.replaceFirst("hi!", "");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder1.appendln((float) 4);
        java.io.Closeable[][] closeableArray28 = new java.io.Closeable[][] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.appendAll(closeableArray28);
        boolean boolean31 = strBuilder27.startsWith("");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(closeableArray28);
        org.junit.Assert.assertArrayEquals(closeableArray28, new java.io.Closeable[][] {});
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test671");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder13.appendln(stringBuilder14);
        org.apache.commons.lang3.text.StrMatcher strMatcher16 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.deleteAll(strMatcher16);
        java.io.Writer writer18 = strBuilder17.asWriter();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(writer18);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test672");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder10.append((long) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder10.appendSeparator('#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder24.deleteFirst('a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "38) test672(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test673");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder5.appendFixedWidthPadRight(1, (int) (short) 1, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder5.deleteAll("a");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test674");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.lang.String> strSupplier6 = null;
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.toString(serializableSupplierArray3, strSupplier6);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test675");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.insert((int) (byte) 0, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.replaceAll(strMatcher5, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.appendSeparator('#');
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test676");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder10.replaceFirst('a', '#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder10.insert((-1427619041), 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -1427619041");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test677");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder26.appendln('#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder28);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test678");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder15.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder15.minimizeCapacity();
        java.lang.String[] strArray26 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.min(strArray26);
        java.lang.Class<?> wildcardClass28 = strArray26.getClass();
        java.lang.String[] strArray33 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str34 = org.apache.commons.lang3.ObjectUtils.min(strArray33);
        java.lang.Class<?> wildcardClass35 = strArray33.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement37 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass35, "hi!");
        java.lang.String[] strArray42 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str43 = org.apache.commons.lang3.ObjectUtils.min(strArray42);
        java.lang.Class<?> wildcardClass44 = strArray42.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement46 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass44, "hi!");
        java.lang.String[] strArray51 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str52 = org.apache.commons.lang3.ObjectUtils.min(strArray51);
        java.lang.Class<?> wildcardClass53 = strArray51.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement55 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass53, "hi!");
        java.lang.String[] strArray60 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str61 = org.apache.commons.lang3.ObjectUtils.min(strArray60);
        java.lang.Class<?> wildcardClass62 = strArray60.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement64 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass62, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray65 = new java.lang.reflect.GenericDeclaration[] { wildcardClass28, wildcardClass35, wildcardClass44, wildcardClass53, wildcardClass62 };
        java.lang.reflect.GenericDeclaration genericDeclaration66 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder21.appendWithSeparators((java.lang.Object[]) genericDeclarationArray65, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder70.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder70, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder76 = strBuilder70.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer77 = strBuilder70.asTokenizer();
        boolean boolean78 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) "7c49936", (java.lang.Object) strTokenizer77);
        org.apache.commons.lang3.text.StrBuilder strBuilder80 = strBuilder10.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer77, "158600f");
        org.apache.commons.lang3.text.StrBuilder strBuilder81 = strBuilder10.appendNewLine();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(wildcardClass28);
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNotNull(wildcardClass35);
        org.junit.Assert.assertNotNull(annotatedElement37);
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "" + "'", str43, "");
        org.junit.Assert.assertNotNull(wildcardClass44);
        org.junit.Assert.assertNotNull(annotatedElement46);
        org.junit.Assert.assertNotNull(strArray51);
        org.junit.Assert.assertArrayEquals(strArray51, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertNotNull(wildcardClass53);
        org.junit.Assert.assertNotNull(annotatedElement55);
        org.junit.Assert.assertNotNull(strArray60);
        org.junit.Assert.assertArrayEquals(strArray60, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "" + "'", str61, "");
        org.junit.Assert.assertNotNull(wildcardClass62);
        org.junit.Assert.assertNotNull(annotatedElement64);
        org.junit.Assert.assertNotNull(genericDeclarationArray65);
        org.junit.Assert.assertNotNull(genericDeclaration66);
        org.junit.Assert.assertNotNull(strBuilder68);
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertNotNull(strBuilder76);
        org.junit.Assert.assertNotNull(strTokenizer77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(strBuilder80);
        org.junit.Assert.assertNotNull(strBuilder81);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test679");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(stringBuilder7);
        org.apache.commons.lang3.text.StrTokenizer strTokenizer9 = strBuilder8.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher13 = null;
        int int15 = strBuilder11.lastIndexOf(strMatcher13, (int) (byte) 100);
        java.lang.String str17 = strBuilder11.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder20.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder20.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder20.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        int int27 = strBuilder25.lastIndexOf(' ');
        java.util.stream.IntStream intStream28 = strBuilder25.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder25.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder25.minimizeCapacity();
        java.lang.String[] strArray36 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str37 = org.apache.commons.lang3.ObjectUtils.min(strArray36);
        java.lang.Class<?> wildcardClass38 = strArray36.getClass();
        java.lang.String[] strArray43 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str44 = org.apache.commons.lang3.ObjectUtils.min(strArray43);
        java.lang.Class<?> wildcardClass45 = strArray43.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement47 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass45, "hi!");
        java.lang.String[] strArray52 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str53 = org.apache.commons.lang3.ObjectUtils.min(strArray52);
        java.lang.Class<?> wildcardClass54 = strArray52.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement56 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass54, "hi!");
        java.lang.String[] strArray61 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str62 = org.apache.commons.lang3.ObjectUtils.min(strArray61);
        java.lang.Class<?> wildcardClass63 = strArray61.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement65 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass63, "hi!");
        java.lang.String[] strArray70 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str71 = org.apache.commons.lang3.ObjectUtils.min(strArray70);
        java.lang.Class<?> wildcardClass72 = strArray70.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement74 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass72, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray75 = new java.lang.reflect.GenericDeclaration[] { wildcardClass38, wildcardClass45, wildcardClass54, wildcardClass63, wildcardClass72 };
        java.lang.reflect.GenericDeclaration genericDeclaration76 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray75);
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder31.appendWithSeparators((java.lang.Object[]) genericDeclarationArray75, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder80 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder80.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder80, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder80.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer87 = strBuilder80.asTokenizer();
        boolean boolean88 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) "7c49936", (java.lang.Object) strTokenizer87);
        org.apache.commons.lang3.text.StrBuilder strBuilder90 = strBuilder20.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer87, "158600f");
        java.util.ListIterator<java.lang.String> strItor91 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.util.ListIterator<java.lang.String>) strTokenizer9, (java.util.ListIterator<java.lang.String>) strTokenizer87);
        java.util.function.Supplier<java.lang.String> strSupplier92 = null;
        java.lang.String str93 = org.apache.commons.lang3.ObjectUtils.toString((java.util.Iterator<java.lang.String>) strTokenizer87, strSupplier92);
        org.apache.commons.lang3.text.StrTokenizer strTokenizer94 = org.apache.commons.lang3.ObjectUtils.clone(strTokenizer87);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strTokenizer9);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertNotNull(intStream28);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strArray36);
        org.junit.Assert.assertArrayEquals(strArray36, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertNotNull(wildcardClass38);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "" + "'", str44, "");
        org.junit.Assert.assertNotNull(wildcardClass45);
        org.junit.Assert.assertNotNull(annotatedElement47);
        org.junit.Assert.assertNotNull(strArray52);
        org.junit.Assert.assertArrayEquals(strArray52, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "" + "'", str53, "");
        org.junit.Assert.assertNotNull(wildcardClass54);
        org.junit.Assert.assertNotNull(annotatedElement56);
        org.junit.Assert.assertNotNull(strArray61);
        org.junit.Assert.assertArrayEquals(strArray61, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "" + "'", str62, "");
        org.junit.Assert.assertNotNull(wildcardClass63);
        org.junit.Assert.assertNotNull(annotatedElement65);
        org.junit.Assert.assertNotNull(strArray70);
        org.junit.Assert.assertArrayEquals(strArray70, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertNotNull(wildcardClass72);
        org.junit.Assert.assertNotNull(annotatedElement74);
        org.junit.Assert.assertNotNull(genericDeclarationArray75);
        org.junit.Assert.assertNotNull(genericDeclaration76);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(strBuilder86);
        org.junit.Assert.assertNotNull(strTokenizer87);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(strBuilder90);
        org.junit.Assert.assertNotNull(strItor91);
        org.junit.Assert.assertNotNull(strTokenizer94);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test680");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder7.appendPadding((int) (byte) 1, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str62 = strBuilder59.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer65 = strBuilder64.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder66 = strBuilder59.appendln(stringBuffer65);
        java.util.function.Supplier<java.lang.String> strSupplier67 = null;
        java.lang.String str68 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer65, strSupplier67);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer71 = strBuilder70.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher72 = null;
        int int74 = strBuilder70.lastIndexOf(strMatcher72, (int) (byte) 100);
        java.lang.String str76 = strBuilder70.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder79 = strBuilder70.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder80 = strBuilder79.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder81 = strBuilder79.clear();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer65, (java.lang.Object) strBuilder79);
        org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Appendable) strBuilder57, (java.lang.Object) strBuilder79);
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder57.insert((int) (byte) 52, "a");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder57);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "" + "'", str62, "");
        org.junit.Assert.assertNotNull(stringBuffer65);
        org.junit.Assert.assertNotNull(strBuilder66);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "" + "'", str68, "");
        org.junit.Assert.assertNotNull(stringBuffer71);
        org.junit.Assert.assertEquals(stringBuffer71.toString(), "");
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + (-1) + "'", int74 == (-1));
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "" + "'", str76, "");
        org.junit.Assert.assertNotNull(strBuilder79);
        org.junit.Assert.assertNotNull(strBuilder80);
        org.junit.Assert.assertNotNull(strBuilder81);
        org.junit.Assert.assertNotNull(strBuilder86);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test681");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder11.clear();
        boolean boolean14 = strBuilder12.startsWith("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.appendPadding((int) (short) 35, '#');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test682");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer4 = strBuilder3.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        int int8 = strBuilder6.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder6.setNewLineText("hi!");
        boolean boolean12 = strBuilder6.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder6.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder15.insert((int) (byte) 0, "hi!");
        java.lang.String str19 = strBuilder18.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder18.replaceAll(strMatcher20, "");
        int int24 = strBuilder22.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.deleteAll("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        int int30 = strBuilder28.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder28.setNewLineText("hi!");
        boolean boolean34 = strBuilder28.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder28.appendSeparator('a', (int) (short) -1);
        int int39 = strBuilder28.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder28.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder43 = strBuilder28.toStringBuilder();
        java.lang.StringBuilder stringBuilder44 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder43);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder26.appendln(stringBuilder44);
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer48 = strBuilder47.toStringBuffer();
        char[] charArray55 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder47.appendln(charArray55);
        java.lang.String str58 = strBuilder47.leftString(32);
        boolean boolean59 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder26, (java.lang.Object) str58);
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer4, (java.lang.Object) str58);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder1.appendln(stringBuffer4, 100129473, 100129473);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(stringBuilder43);
        org.junit.Assert.assertEquals(stringBuilder43.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder44);
        org.junit.Assert.assertEquals(stringBuilder44.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(stringBuffer48);
        org.junit.Assert.assertEquals(stringBuffer48.toString(), "");
        org.junit.Assert.assertNotNull(charArray55);
        org.junit.Assert.assertArrayEquals(charArray55, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder56);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "##4aa4\r\n" + "'", str58, "##4aa4\r\n");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test683");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator("7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.appendSeparator('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        java.util.stream.IntStream intStream17 = strBuilder14.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder14.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder14.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher21 = null;
        boolean boolean22 = strBuilder20.contains(strMatcher21);
        java.lang.StringBuilder stringBuilder23 = strBuilder20.toStringBuilder();
        java.util.function.Supplier<java.lang.String> strSupplier24 = null;
        java.lang.String str25 = org.apache.commons.lang3.ObjectUtils.toString(stringBuilder23, strSupplier24);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder12.append(stringBuilder23, 25, (int) (byte) 4);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(intStream17);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(stringBuilder23);
        org.junit.Assert.assertEquals(stringBuilder23.toString(), "0.0\r\n");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "0.0\r\n" + "'", str25, "0.0\r\n");
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test684");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln('a');
        java.lang.String str12 = strBuilder1.substring((int) (short) 0);
        java.io.Writer writer13 = strBuilder1.asWriter();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.clear();
        java.lang.StringBuilder stringBuilder15 = strBuilder14.toStringBuilder();
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(writer13);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(stringBuilder15);
        org.junit.Assert.assertEquals(stringBuilder15.toString(), "");
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test685");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.trim();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test686");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("32.0");
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test687");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.ensureCapacity(2);
        int int14 = strBuilder11.capacity();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 32 + "'", int14 == 32);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test688");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        boolean boolean16 = org.apache.commons.lang3.ObjectUtils.allNull(objArray13);
        boolean boolean17 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.allNull(objArray13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test689");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        java.nio.CharBuffer charBuffer14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.append(charBuffer14, (int) (short) 100, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.deleteFirst(' ');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test690");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (short) 35);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 35 + "'", byte1 == (byte) 35);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test691");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int10 = strBuilder1.indexOf(strMatcher9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test692");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str22 = strBuilder19.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer25 = strBuilder24.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.appendln(stringBuffer25);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder17.append(stringBuffer25, (int) (short) 0, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder29.setNewLineText("a");
        int int33 = strBuilder29.indexOf('a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(stringBuffer25);
        org.junit.Assert.assertEquals(stringBuffer25.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test693");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder10.indexOf(strMatcher14, (int) ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder10.appendSeparator('#', (int) ' ');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test694");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.append(' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        int int16 = strBuilder14.indexOf(strMatcher15);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder14.appendSeparator('a', (int) (short) 52);
        java.io.Reader reader20 = strBuilder14.asReader();
        org.apache.commons.lang3.text.StrMatcher strMatcher21 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder14.deleteAll(strMatcher21);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(reader20);
        org.junit.Assert.assertNotNull(strBuilder22);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test695");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.replaceAll('4', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder9.deleteFirst("6fcbeb8e");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        int int18 = strBuilder16.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder16.setNewLineText("hi!");
        boolean boolean22 = strBuilder16.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder16.appendSeparator('a', (int) (short) -1);
        java.lang.String str28 = strBuilder25.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder25.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        int int34 = strBuilder32.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder32.setNewLineText("hi!");
        boolean boolean38 = strBuilder32.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder41.insert((int) (byte) 0, "hi!");
        java.lang.String str45 = strBuilder44.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher46 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.replaceAll(strMatcher46, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str53 = strBuilder50.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer56 = strBuilder55.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder50.appendln(stringBuffer56);
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder48.append(stringBuffer56, (int) (short) 0, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder25.appendln(stringBuffer56, (int) (byte) 0, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder14.append(stringBuffer56);
        org.apache.commons.lang3.text.StrBuilder strBuilder66 = new org.apache.commons.lang3.text.StrBuilder("");
        int int68 = strBuilder66.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder66.setNewLineText("hi!");
        boolean boolean72 = strBuilder66.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder75 = strBuilder66.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder75.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher79 = null;
        boolean boolean80 = strBuilder78.contains(strMatcher79);
        int int83 = strBuilder78.lastIndexOf("0aaaaaaaaachi!", (int) (short) 0);
        java.util.stream.IntStream intStream84 = strBuilder78.codePoints();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer56, (java.lang.Object) strBuilder78);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "39) test695(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "hi!" + "'", str45, "hi!");
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "" + "'", str53, "");
        org.junit.Assert.assertNotNull(stringBuffer56);
        org.junit.Assert.assertNotNull(strBuilder57);
        org.junit.Assert.assertNotNull(strBuilder60);
        org.junit.Assert.assertNotNull(strBuilder63);
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + (-1) + "'", int68 == (-1));
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(strBuilder75);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + (-1) + "'", int83 == (-1));
        org.junit.Assert.assertNotNull(intStream84);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test696");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(charBuffer5, (int) (short) 35, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        java.io.Closeable[] closeableArray17 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendAll(closeableArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder10.append("", (java.lang.Object[]) closeableArray17);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertNotNull(closeableArray17);
        org.junit.Assert.assertArrayEquals(closeableArray17, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test697");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.appendSeparator(' ', 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder11.replaceAll("32b5b8c5", "62c04d04");
        org.apache.commons.lang3.text.StrMatcher strMatcher18 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.replaceFirst(strMatcher18, "0");
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder20);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test698");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        java.lang.String str7 = strBuilder6.getNullText();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder6.deleteAll("71dfb06d");
        java.nio.CharBuffer charBuffer10 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder6.append(charBuffer10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test699");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        char[] charArray13 = strBuilder10.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.appendln(4);
        boolean boolean16 = strBuilder15.isEmpty();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] {});
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test700");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        java.util.function.Supplier<java.lang.String> strSupplier9 = null;
        java.lang.String str10 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer7, strSupplier9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer13 = strBuilder12.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder12.lastIndexOf(strMatcher14, (int) (byte) 100);
        java.lang.String str18 = strBuilder12.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder12.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder21.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder21.clear();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer7, (java.lang.Object) strBuilder21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Appendable appendable25 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.Appendable) strBuilder21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: object");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(stringBuffer13);
        org.junit.Assert.assertEquals(stringBuffer13.toString(), "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test701");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder(0);
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test702");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        int int24 = strBuilder7.lastIndexOf(' ');
        int int27 = strBuilder7.lastIndexOf('4', 210414397);
        java.lang.String str28 = strBuilder7.getNewLineText();
        int int30 = strBuilder7.indexOf(' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test703");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        int int57 = strBuilder54.lastIndexOf('4', 10);
        int int59 = strBuilder54.indexOf("745d3739");
        org.apache.commons.lang3.text.StrMatcher strMatcher60 = null;
        int int61 = strBuilder54.lastIndexOf(strMatcher60);
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder54.insert((int) (short) 97, '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + (-1) + "'", int61 == (-1));
        org.junit.Assert.assertNotNull(strBuilder64);
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test704");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        boolean boolean23 = strBuilder17.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder26.insert((int) (byte) 0, "hi!");
        java.lang.String str30 = strBuilder29.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher31 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.replaceAll(strMatcher31, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str38 = strBuilder35.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer41 = strBuilder40.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder35.appendln(stringBuffer41);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder33.append(stringBuffer41, (int) (short) 0, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder10.appendln(stringBuffer41, (int) (byte) 0, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder48.append((long) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder48.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder52.appendln((float) ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = new org.apache.commons.lang3.text.StrBuilder("");
        int int58 = strBuilder56.lastIndexOf(' ');
        java.util.stream.IntStream intStream59 = strBuilder56.codePoints();
        int int62 = strBuilder56.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder56.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder65.appendln(210414397);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder52.appendln(strBuilder67);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(stringBuffer41);
        org.junit.Assert.assertEquals(stringBuffer41.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + (-1) + "'", int58 == (-1));
        org.junit.Assert.assertNotNull(intStream59);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + (-1) + "'", int62 == (-1));
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder68);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test705");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendAll(closeableArray5);
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test706");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder17.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder26.append(strBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder24.appendln(strBuilder38);
        java.lang.String str41 = strBuilder38.leftString(0);
        int int44 = strBuilder38.lastIndexOf('4', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test707");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder9.appendNull();
        java.io.Reader reader11 = strBuilder9.asReader();
        java.io.Writer writer12 = strBuilder9.asWriter();
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "40) test707(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "7c49936" + "'", str6, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(reader11);
        org.junit.Assert.assertNotNull(writer12);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test708");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((-1146045213));
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test709");
        java.io.Reader[] readerArray0 = new java.io.Reader[] {};
        java.io.Reader reader1 = org.apache.commons.lang3.ObjectUtils.mode(readerArray0);
        org.junit.Assert.assertNotNull(readerArray0);
        org.junit.Assert.assertArrayEquals(readerArray0, new java.io.Reader[] {});
        org.junit.Assert.assertNull(reader1);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test710");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendFixedWidthPadLeft(1367086592, (int) (byte) 35, '#');
        java.util.stream.IntStream intStream6 = strBuilder5.chars();
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(intStream6);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test711");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder5.appendSeparator('a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test712");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrMatcher strMatcher12 = null;
        int int13 = strBuilder11.indexOf(strMatcher12);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        int int21 = strBuilder15.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder15.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        int int29 = strBuilder27.lastIndexOf(' ');
        java.util.stream.IntStream intStream30 = strBuilder27.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder27.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder27.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        boolean boolean35 = strBuilder33.contains(strMatcher34);
        java.lang.StringBuilder stringBuilder36 = strBuilder33.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder15.appendln(stringBuilder36);
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder36);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder11.append(stringBuilder36, (int) '4', 100129473);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertNotNull(intStream30);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(stringBuilder36);
        org.junit.Assert.assertEquals(stringBuilder36.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder37);
// flaky "41) test712(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str38 + "' != '" + "87ba7f6" + "'", str38, "87ba7f6");
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test713");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        boolean boolean13 = strBuilder1.endsWith("");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder1.appendFixedWidthPadLeft((int) (byte) 32, 5, ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test714");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder15.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder15.minimizeCapacity();
        java.lang.String[] strArray26 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.min(strArray26);
        java.lang.Class<?> wildcardClass28 = strArray26.getClass();
        java.lang.String[] strArray33 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str34 = org.apache.commons.lang3.ObjectUtils.min(strArray33);
        java.lang.Class<?> wildcardClass35 = strArray33.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement37 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass35, "hi!");
        java.lang.String[] strArray42 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str43 = org.apache.commons.lang3.ObjectUtils.min(strArray42);
        java.lang.Class<?> wildcardClass44 = strArray42.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement46 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass44, "hi!");
        java.lang.String[] strArray51 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str52 = org.apache.commons.lang3.ObjectUtils.min(strArray51);
        java.lang.Class<?> wildcardClass53 = strArray51.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement55 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass53, "hi!");
        java.lang.String[] strArray60 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str61 = org.apache.commons.lang3.ObjectUtils.min(strArray60);
        java.lang.Class<?> wildcardClass62 = strArray60.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement64 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass62, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray65 = new java.lang.reflect.GenericDeclaration[] { wildcardClass28, wildcardClass35, wildcardClass44, wildcardClass53, wildcardClass62 };
        java.lang.reflect.GenericDeclaration genericDeclaration66 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder21.appendWithSeparators((java.lang.Object[]) genericDeclarationArray65, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder70.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder70, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder76 = strBuilder70.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer77 = strBuilder70.asTokenizer();
        boolean boolean78 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) "7c49936", (java.lang.Object) strTokenizer77);
        org.apache.commons.lang3.text.StrBuilder strBuilder80 = strBuilder13.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer77, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = new org.apache.commons.lang3.text.StrBuilder("");
        int int84 = strBuilder82.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder82.setNewLineText("hi!");
        boolean boolean88 = strBuilder82.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder91 = strBuilder82.appendSeparator('a', (int) (short) -1);
        int int93 = strBuilder82.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder95 = strBuilder82.append(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder96 = strBuilder13.append(strBuilder82);
        int int98 = strBuilder82.lastIndexOf('4');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(wildcardClass28);
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNotNull(wildcardClass35);
        org.junit.Assert.assertNotNull(annotatedElement37);
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "" + "'", str43, "");
        org.junit.Assert.assertNotNull(wildcardClass44);
        org.junit.Assert.assertNotNull(annotatedElement46);
        org.junit.Assert.assertNotNull(strArray51);
        org.junit.Assert.assertArrayEquals(strArray51, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertNotNull(wildcardClass53);
        org.junit.Assert.assertNotNull(annotatedElement55);
        org.junit.Assert.assertNotNull(strArray60);
        org.junit.Assert.assertArrayEquals(strArray60, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "" + "'", str61, "");
        org.junit.Assert.assertNotNull(wildcardClass62);
        org.junit.Assert.assertNotNull(annotatedElement64);
        org.junit.Assert.assertNotNull(genericDeclarationArray65);
        org.junit.Assert.assertNotNull(genericDeclaration66);
        org.junit.Assert.assertNotNull(strBuilder68);
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertNotNull(strBuilder76);
        org.junit.Assert.assertNotNull(strTokenizer77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(strBuilder80);
        org.junit.Assert.assertTrue("'" + int84 + "' != '" + (-1) + "'", int84 == (-1));
        org.junit.Assert.assertNotNull(strBuilder86);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(strBuilder91);
        org.junit.Assert.assertTrue("'" + int93 + "' != '" + (-1) + "'", int93 == (-1));
        org.junit.Assert.assertNotNull(strBuilder95);
        org.junit.Assert.assertNotNull(strBuilder96);
        org.junit.Assert.assertTrue("'" + int98 + "' != '" + (-1) + "'", int98 == (-1));
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test715");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrMatcher strMatcher11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst(strMatcher11);
        int int14 = strBuilder12.indexOf("c3173eb");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder12.appendln(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder16.append((double) (short) 97);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test716");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        boolean boolean56 = strBuilder7.contains(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder7.appendln('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = new org.apache.commons.lang3.text.StrBuilder("");
        int int62 = strBuilder60.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder60.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder64.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder64.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder69 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder69.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder69, (java.lang.Object) (short) 0);
        java.lang.String str74 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder69);
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder69.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder67.appendln(strBuilder69);
        char[] charArray84 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray85 = strBuilder69.getChars(charArray84);
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder7.append(charArray84);
        org.apache.commons.lang3.text.StrBuilder strBuilder88 = strBuilder86.appendln('a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + (-1) + "'", int62 == (-1));
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder71);
// flaky "42) test716(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str74 + "' != '" + "7c49936" + "'", str74, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertNotNull(charArray84);
        org.junit.Assert.assertArrayEquals(charArray84, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray85);
// flaky "9) test716(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray85, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
        org.junit.Assert.assertNotNull(strBuilder86);
        org.junit.Assert.assertNotNull(strBuilder88);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test717");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        java.io.Reader reader14 = strBuilder11.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder11.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder11.insert(0, (double) 1L);
        java.lang.String str19 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strBuilder18);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(reader14);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test718");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendSeparator("0", 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.deleteAll(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder1.setNewLineText("158600f");
        boolean boolean28 = strBuilder26.contains(' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test719");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        boolean boolean11 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test720");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        boolean boolean9 = strBuilder8.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder8.appendFixedWidthPadLeft((int) (short) 100, (int) (byte) -1, 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder13.lastIndexOf(strMatcher14, (int) '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.append(10.0f);
        boolean boolean19 = strBuilder18.isEmpty();
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test721");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = new org.apache.commons.lang3.text.StrBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = new org.apache.commons.lang3.text.StrBuilder("");
        int int4 = strBuilder2.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder2.setNewLineText("hi!");
        boolean boolean8 = strBuilder2.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder2.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.insert((int) (byte) 0, "hi!");
        boolean boolean16 = strBuilder14.contains('a');
        boolean boolean17 = strBuilder14.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder14.append(stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder0.append(stringBuilder40);
        org.apache.commons.lang3.text.StrMatcher strMatcher45 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder44.replace(strMatcher45, "48c2e2c0", 100129473, (int) (short) 4, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex > endIndex");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertEquals(stringBuilder40.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "43) test721(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "331498cc" + "'", str42, "331498cc");
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test722");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        int int15 = strBuilder12.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.append(true);
        org.apache.commons.lang3.text.StrMatcher strMatcher18 = null;
        boolean boolean19 = strBuilder17.contains(strMatcher18);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test723");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder4.setLength(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.trim();
        org.apache.commons.lang3.text.StrTokenizer strTokenizer12 = strBuilder10.asTokenizer();
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strTokenizer12);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test724");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder7.setNullText("47f3a974");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder12.clear();
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test725");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str5 = strBuilder2.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder2.appendln(stringBuffer8);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder2.appendSeparator("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = org.apache.commons.lang3.ObjectUtils.getIfNull(strBuilder0, strBuilder2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test726");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder6.appendPadding(35, '#');
        int int12 = strBuilder6.indexOf("c3173eb", 32);
        char char14 = strBuilder6.charAt((int) (short) 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str19 = strBuilder16.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer22 = strBuilder21.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder16.appendln(stringBuffer22);
        boolean boolean24 = strBuilder23.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder23.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder23.replaceFirst("49302568", "7ba366bc");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder6.append((java.lang.Object) "7ba366bc");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + char14 + "' != '" + '#' + "'", char14 == '#');
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNotNull(stringBuffer22);
        org.junit.Assert.assertEquals(stringBuffer22.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test727");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendAll(closeableArray5);
        boolean boolean8 = strBuilder1.startsWith("2cbac8c8");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.replaceAll("fd2defd", "0hi!");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test728");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        java.lang.String str20 = strBuilder1.getNullText();
        java.util.stream.IntStream intStream21 = strBuilder1.chars();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str26 = strBuilder23.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer29 = strBuilder28.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder23.appendln(stringBuffer29);
        java.util.function.Supplier<java.lang.String> strSupplier31 = null;
        java.lang.String str32 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer29, strSupplier31);
        java.util.stream.IntStream intStream33 = stringBuffer29.chars();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder1.appendln(stringBuffer29, 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: length must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(stringBuffer29);
        org.junit.Assert.assertEquals(stringBuffer29.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(intStream33);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test729");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder10.append((long) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder10.append(true);
        boolean boolean25 = strBuilder23.contains("fc33baa");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "44) test729(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test730");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.insert(210414397, 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 210414397");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test731");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        int int15 = strBuilder12.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder12.append(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder17.insert(1367086592, (double) 759628859);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 1367086592");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test732");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.append((int) (short) 100);
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        boolean boolean11 = strBuilder9.contains(strMatcher10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test733");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder26.appendFixedWidthPadRight((int) 'a', (int) '4', '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder31.append((-1L));
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder33.appendln((double) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test734");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.replaceAll("7ba366bc", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.deleteAll('a');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test735");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(stringBuilder7);
        boolean boolean10 = strBuilder8.startsWith("0");
        java.lang.String str11 = strBuilder8.getNullText();
        int int14 = strBuilder8.lastIndexOf('4', (int) (short) 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        int int18 = strBuilder16.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder16.setNewLineText("hi!");
        boolean boolean21 = strBuilder16.isEmpty();
        boolean boolean23 = strBuilder16.endsWith("0");
        int int26 = strBuilder16.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder16.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder16.replaceAll("0aaaaaaaaachi!", "##4aa4\r\n");
        boolean boolean32 = strBuilder16.isEmpty();
        strBuilder8.appendTo((java.lang.Appendable) strBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder8.appendln((-44));
        java.lang.String str36 = strBuilder35.getNullText();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNull(str36);
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test736");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        int int25 = strBuilder23.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.setNewLineText("hi!");
        boolean boolean29 = strBuilder23.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder23.appendSeparator('a', (int) (short) -1);
        int int34 = strBuilder23.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder23.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder38 = strBuilder23.toStringBuilder();
        java.lang.StringBuilder stringBuilder39 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder38);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder21.appendln(stringBuilder39);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer43 = strBuilder42.toStringBuffer();
        char[] charArray50 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder42.appendln(charArray50);
        java.lang.String str53 = strBuilder42.leftString(32);
        boolean boolean54 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder21, (java.lang.Object) str53);
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder21.appendln((long) (byte) 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(stringBuilder38);
        org.junit.Assert.assertEquals(stringBuilder38.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder39);
        org.junit.Assert.assertEquals(stringBuilder39.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(stringBuffer43);
        org.junit.Assert.assertEquals(stringBuffer43.toString(), "");
        org.junit.Assert.assertNotNull(charArray50);
        org.junit.Assert.assertArrayEquals(charArray50, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "##4aa4\r\n" + "'", str53, "##4aa4\r\n");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(strBuilder56);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test737");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        java.lang.Object[] objArray17 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.append("71dfb06d", objArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        java.util.stream.IntStream intStream23 = strBuilder20.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder20.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        int int30 = strBuilder28.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder28.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder33 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder28.append(stringBuilder33, (int) (short) 0, (int) (short) 0);
        boolean boolean37 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder36);
        strBuilder20.appendTo((java.lang.Appendable) strBuilder36);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder36.appendSeparator(' ', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer44 = strBuilder43.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher45 = null;
        int int47 = strBuilder43.lastIndexOf(strMatcher45, (int) (byte) 100);
        java.lang.String str49 = strBuilder43.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder43.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder52.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder52.clear();
        char[] charArray55 = strBuilder52.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = new org.apache.commons.lang3.text.StrBuilder("");
        int int59 = strBuilder57.lastIndexOf(' ');
        java.util.stream.IntStream intStream60 = strBuilder57.codePoints();
        int int63 = strBuilder57.lastIndexOf('a', (int) (short) 100);
        boolean boolean65 = strBuilder57.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder57.deleteAll('a');
        java.lang.Object[] objArray69 = new java.lang.Object[] {};
        boolean boolean70 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray69);
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder57.append("0aaaaaaaaachi!", objArray69);
        org.apache.commons.lang3.text.StrBuilder strBuilder73 = strBuilder71.setLength((int) (byte) 10);
        char[] charArray76 = strBuilder73.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder52.appendln(charArray76);
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder41.appendln(charArray76);
        org.apache.commons.lang3.text.StrBuilder strBuilder79 = strBuilder18.appendln(charArray76);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(intStream23);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(stringBuffer44);
        org.junit.Assert.assertEquals(stringBuffer44.toString(), "");
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + (-1) + "'", int47 == (-1));
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "" + "'", str49, "");
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(charArray55);
        org.junit.Assert.assertArrayEquals(charArray55, new char[] {});
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertNotNull(intStream60);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + (-1) + "'", int63 == (-1));
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(objArray69);
        org.junit.Assert.assertArrayEquals(objArray69, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(strBuilder71);
        org.junit.Assert.assertNotNull(strBuilder73);
        org.junit.Assert.assertNotNull(charArray76);
        org.junit.Assert.assertArrayEquals(charArray76, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertNotNull(strBuilder78);
        org.junit.Assert.assertNotNull(strBuilder79);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test738");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.appendNewLine();
        org.apache.commons.lang3.text.StrMatcher strMatcher13 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder12.replaceFirst(strMatcher13, "1d083d45");
        boolean boolean17 = strBuilder15.endsWith("20824f1d");
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test739");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        int int8 = strBuilder6.indexOf(' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder6.indexOf(strMatcher9, 100);
        java.lang.Class<?> wildcardClass12 = strBuilder6.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test740");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder4.setLength(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.trim();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.append((double) (byte) 0);
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test741");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.setNewLineText("59b28e4");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.appendNull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test742");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        java.io.Writer writer20 = strBuilder1.asWriter();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder1.delete(0, 48);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(writer20);
        org.junit.Assert.assertNotNull(strBuilder23);
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test743");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        int int24 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder7.appendln(stringBuffer27);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder7.replaceFirst("ed870c0", "2a306fc");
        boolean boolean32 = strBuilder31.isNotEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test744");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        char[] charArray13 = strBuilder10.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        java.util.stream.IntStream intStream18 = strBuilder15.codePoints();
        int int21 = strBuilder15.lastIndexOf('a', (int) (short) 100);
        boolean boolean23 = strBuilder15.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.deleteAll('a');
        java.lang.Object[] objArray27 = new java.lang.Object[] {};
        boolean boolean28 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray27);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder15.append("0aaaaaaaaachi!", objArray27);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder29.setLength((int) (byte) 10);
        char[] charArray34 = strBuilder31.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder10.appendln(charArray34);
        boolean boolean36 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) charArray34);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(objArray27);
        org.junit.Assert.assertArrayEquals(objArray27, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test745");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.appendSeparator('a', (int) 'a');
        char[] charArray23 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder19.appendln(charArray23);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        java.util.stream.IntStream intStream29 = strBuilder26.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder26.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = new org.apache.commons.lang3.text.StrBuilder("");
        int int36 = strBuilder34.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder34.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder39 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder34.append(stringBuilder39, (int) (short) 0, (int) (short) 0);
        boolean boolean43 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder42);
        strBuilder26.appendTo((java.lang.Appendable) strBuilder42);
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder19, (java.lang.Object) strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder26.replaceFirst("fc33baa", "3629301d");
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder26.trim();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "45) test745(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(intStream29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder49);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test746");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(charBuffer5, (int) (short) 35, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.appendln((double) (byte) 97);
        int int13 = strBuilder10.indexOf("c7cf8c4", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test747");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder13.setNullText("0");
        int int17 = strBuilder15.lastIndexOf('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder19.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder19, (java.lang.Object) (short) 0);
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder19);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder19.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer30 = strBuilder29.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher31 = null;
        int int33 = strBuilder29.lastIndexOf(strMatcher31, (int) (byte) 100);
        java.lang.String str35 = strBuilder29.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder38.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder38.clear();
        char[] charArray41 = strBuilder38.toCharArray();
        char[] charArray42 = strBuilder27.getChars(charArray41);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder15.appendln(charArray41, (int) (byte) 10, (-1892415942));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid startIndex: 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
// flaky "46) test747(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str24 + "' != '" + "7c49936" + "'", str24, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(stringBuffer30);
        org.junit.Assert.assertEquals(stringBuffer30.toString(), "");
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(charArray41);
        org.junit.Assert.assertArrayEquals(charArray41, new char[] {});
        org.junit.Assert.assertNotNull(charArray42);
// flaky "10) test747(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray42, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'a', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test748");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder17.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder26.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder26, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder26.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer33 = strBuilder26.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder24.appendAll((java.util.Iterator<java.lang.String>) strTokenizer33);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strTokenizer33);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test749");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) '#');
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test750");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.ensureCapacity(0);
        int int11 = strBuilder5.lastIndexOf("3adcb204", (-62));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test751");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        int int15 = strBuilder12.lastIndexOf('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder21.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder21.deleteFirst("");
        java.io.Writer writer25 = strBuilder21.asWriter();
        boolean boolean26 = strBuilder12.equals((java.lang.Object) writer25);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder12.deleteCharAt(0);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(writer25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test752");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.setLength((int) (byte) 10);
        char[] charArray20 = strBuilder17.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str25 = strBuilder22.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer28 = strBuilder27.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder22.appendln(stringBuffer28);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder17.append(stringBuffer28);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder17.appendSeparator('#', '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder17.appendln((int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { 'a' });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(stringBuffer28);
        org.junit.Assert.assertEquals(stringBuffer28.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test753");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder1.replaceFirst("hi!", "");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder1.appendln((float) 4);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder1.insert(0, (long) '4');
        boolean boolean31 = strBuilder30.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder30.appendln((long) 129555140);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(strBuilder33);
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test754");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        boolean boolean21 = strBuilder19.contains(strMatcher20);
        java.lang.StringBuilder stringBuilder22 = strBuilder19.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder1.appendln(stringBuilder22);
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer33 = strBuilder32.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        int int36 = strBuilder32.lastIndexOf(strMatcher34, (int) (byte) 100);
        java.lang.String str38 = strBuilder32.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder26.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder26.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder22, (java.lang.Object) strBuilder47);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder47.append((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder50.appendSeparator("0aaaaaaaaachi!", "7c49936");
        java.lang.Appendable appendable54 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.Appendable) strBuilder53);
        java.lang.String str55 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder53);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(stringBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
// flaky "47) test754(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str24 + "' != '" + "27de4b37" + "'", str24, "27de4b37");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(stringBuffer33);
        org.junit.Assert.assertEquals(stringBuffer33.toString(), "");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(appendable54);
// flaky "11) test754(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str55 + "' != '" + "93b22fe" + "'", str55, "93b22fe");
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test755");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        java.util.stream.IntStream intStream16 = strBuilder13.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder13.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        boolean boolean21 = strBuilder19.contains(strMatcher20);
        java.lang.StringBuilder stringBuilder22 = strBuilder19.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder1.appendln(stringBuilder22);
        java.lang.String str24 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer33 = strBuilder32.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        int int36 = strBuilder32.lastIndexOf(strMatcher34, (int) (byte) 100);
        java.lang.String str38 = strBuilder32.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder32.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder26.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder26.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder22, (java.lang.Object) strBuilder47);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder47.append((float) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder50.appendPadding(120, 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(intStream16);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(stringBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
// flaky "48) test755(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str24 + "' != '" + "148d6aaa" + "'", str24, "148d6aaa");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(stringBuffer33);
        org.junit.Assert.assertEquals(stringBuffer33.toString(), "");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder53);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test756");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(charBuffer5, (int) (short) 35, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder8.clear();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test757");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        java.util.function.Supplier<java.lang.String> strSupplier9 = null;
        java.lang.String str10 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer7, strSupplier9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer13 = strBuilder12.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder12.lastIndexOf(strMatcher14, (int) (byte) 100);
        java.lang.String str18 = strBuilder12.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder12.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder21.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder21.clear();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer7, (java.lang.Object) strBuilder21);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder21.appendNewLine();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder27, (java.lang.Object) (short) 0);
        java.lang.String str32 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder27);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder27.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder35.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = new org.apache.commons.lang3.text.StrBuilder("");
        int int40 = strBuilder38.lastIndexOf(' ');
        java.util.stream.IntStream intStream41 = strBuilder38.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder38.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder38.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher45 = null;
        boolean boolean46 = strBuilder44.contains(strMatcher45);
        java.lang.StringBuilder stringBuilder47 = strBuilder44.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder35.append(stringBuilder47);
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder25.append((java.lang.CharSequence) strBuilder48);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(stringBuffer13);
        org.junit.Assert.assertEquals(stringBuffer13.toString(), "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder29);
// flaky "49) test757(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str32 + "' != '" + "7c49936" + "'", str32, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
        org.junit.Assert.assertNotNull(intStream41);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(stringBuilder47);
        org.junit.Assert.assertEquals(stringBuilder47.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder49);
    }

    @Test
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test758");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder6.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer11 = strBuilder10.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.append(stringBuffer11);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder12.appendSeparator("210c977c", "2eee15e");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(stringBuffer11);
        org.junit.Assert.assertEquals(stringBuffer11.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test759");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = null;
        boolean boolean9 = strBuilder1.equals(strBuilder8);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder11.append(strBuilder14);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.append(false);
        java.nio.CharBuffer charBuffer24 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.append(charBuffer24, (int) (short) 100, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder38.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder39.setNewLineText("hi!");
        java.io.Reader reader42 = strBuilder39.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        boolean boolean50 = strBuilder44.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder44.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder53.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder54.setNewLineText("hi!");
        java.io.Reader reader57 = strBuilder54.asReader();
        java.io.Reader reader58 = org.apache.commons.lang3.ObjectUtils.getIfNull(reader42, reader57);
        int int59 = strBuilder23.readFrom((java.lang.Readable) reader58);
        java.lang.Class<java.io.Reader> readerClass60 = org.apache.commons.lang3.ObjectUtils.getClass(reader58);
        int int61 = strBuilder1.readFrom((java.lang.Readable) reader58);
        java.io.Closeable closeable63 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.io.Closeable) reader58, "c7cf8c4");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(reader42);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder56);
        org.junit.Assert.assertNotNull(reader57);
        org.junit.Assert.assertNotNull(reader58);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertNotNull(readerClass60);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertNotNull(closeable63);
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test760");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder27.deleteFirst("a");
        boolean boolean31 = strBuilder27.endsWith("71dfb06d");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder27.clear();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str35 = strBuilder27.substring((-1427619041), 5);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -1427619041");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strBuilder32);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test761");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.deleteAll('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteCharAt((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.append((long) 35);
        int int16 = strBuilder14.lastIndexOf('4');
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test762");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        int int24 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder7.appendln(stringBuffer27);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder7.replaceFirst("ed870c0", "2a306fc");
        int int32 = strBuilder7.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder7.setNewLineText("48f90823");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 3 + "'", int32 == 3);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test763");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.Cloneable[] cloneableArray8 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.appendAll(cloneableArray8);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.insert(100129473, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 100129473");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test764");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        int int8 = strBuilder6.indexOf(' ');
        java.lang.CharSequence charSequence9 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder6.append(charSequence9);
        java.lang.String str11 = strBuilder10.getNewLineText();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test765");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        int int6 = strBuilder1.indexOf("7c49936", (int) (byte) 1);
        org.apache.commons.lang3.text.StrMatcher strMatcher7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceFirst(strMatcher7, "10");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test766");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.replaceAll("385d90ed", "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder18.appendSeparator('4', (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder16.append(strBuilder21);
        boolean boolean24 = strBuilder16.endsWith("3a8425b1");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test767");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        java.lang.String str12 = strBuilder1.leftString(32);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder15.setNewLineText("hi!");
        boolean boolean21 = strBuilder15.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder15.appendSeparator('a', (int) (short) -1);
        java.lang.String str27 = strBuilder24.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder24.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder13.appendln(strBuilder24);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder24.appendNull();
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "##4aa4\r\n" + "'", str12, "##4aa4\r\n");
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder31);
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test768");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.util.stream.IntStream intStream11 = strBuilder10.chars();
        java.lang.String str13 = strBuilder10.leftString((int) (byte) 35);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder10.appendNewLine();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(intStream11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder14);
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test769");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.lastIndexOf("158600f", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test770");
        java.lang.Comparable<java.lang.String> strComparable2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.lang.Comparable<java.lang.String>) "3d41c3fa", (java.lang.Comparable<java.lang.String>) "635d33d2");
        org.junit.Assert.assertEquals("'" + strComparable2 + "' != '" + "3d41c3fa" + "'", strComparable2, "3d41c3fa");
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test771");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        boolean boolean15 = strBuilder13.contains('a');
        boolean boolean16 = strBuilder13.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        int int24 = strBuilder18.lastIndexOf('a', (int) (short) 100);
        boolean boolean26 = strBuilder18.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder18.deleteAll('a');
        java.lang.Object[] objArray30 = new java.lang.Object[] {};
        boolean boolean31 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray30);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder18.append("0aaaaaaaaachi!", objArray30);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder13.appendWithSeparators(objArray30, "8900");
        org.apache.commons.lang3.text.StrMatcher strMatcher35 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder34.deleteFirst(strMatcher35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(objArray30);
        org.junit.Assert.assertArrayEquals(objArray30, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder36);
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test772");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.insert((int) (byte) 0, 'a');
        int int7 = strBuilder1.indexOf('4', 1035641002);
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test773");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        char[] charArray9 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln(charArray9);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder12.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder12, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder12.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer19 = strBuilder12.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer19, "74126a41");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder24.replaceFirst("6c18bbf1", "de8e992e");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder29.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder29, (java.lang.Object) (short) 0);
        boolean boolean34 = strBuilder24.equals(strBuilder29);
        org.apache.commons.lang3.text.StrMatcher strMatcher35 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder24.deleteFirst(strMatcher35);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder24.append((double) 100L);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        int int42 = strBuilder40.lastIndexOf(' ');
        java.util.stream.IntStream intStream43 = strBuilder40.codePoints();
        java.io.Closeable[] closeableArray44 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder40.appendAll(closeableArray44);
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder38.appendWithSeparators((java.lang.Object[]) closeableArray44, "4db0574f");
        int int48 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) closeableArray44);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strTokenizer19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertNotNull(intStream43);
        org.junit.Assert.assertNotNull(closeableArray44);
        org.junit.Assert.assertArrayEquals(closeableArray44, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 1 + "'", int48 == 1);
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test774");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        int int25 = strBuilder23.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.setNewLineText("hi!");
        boolean boolean29 = strBuilder23.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder23.appendSeparator('a', (int) (short) -1);
        int int34 = strBuilder23.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder23.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder38 = strBuilder23.toStringBuilder();
        java.lang.StringBuilder stringBuilder39 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder38);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder21.appendln(stringBuilder39);
        java.lang.String str41 = strBuilder21.getNewLineText();
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder21.append(false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(stringBuilder38);
        org.junit.Assert.assertEquals(stringBuilder38.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder39);
        org.junit.Assert.assertEquals(stringBuilder39.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "hi!" + "'", str41, "hi!");
        org.junit.Assert.assertNotNull(strBuilder43);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test775");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.appendSeparator('a', (int) 'a');
        char[] charArray23 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder19.appendln(charArray23);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        java.util.stream.IntStream intStream29 = strBuilder26.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder26.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = new org.apache.commons.lang3.text.StrBuilder("");
        int int36 = strBuilder34.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder34.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder39 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder34.append(stringBuilder39, (int) (short) 0, (int) (short) 0);
        boolean boolean43 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder42);
        strBuilder26.appendTo((java.lang.Appendable) strBuilder42);
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder19, (java.lang.Object) strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder26.reverse();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder26.insert((-1427619041), (float) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -1427619041");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "50) test775(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(intStream29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(strBuilder46);
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test776");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        boolean boolean15 = strBuilder13.endsWith("7c49936");
        boolean boolean17 = strBuilder13.contains('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher28 = null;
        int int30 = strBuilder26.lastIndexOf(strMatcher28, (int) (byte) 100);
        java.lang.String str32 = strBuilder26.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder20.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder20.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder41.appendln("7c49936", 1, (int) (byte) 1);
        java.lang.String str46 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) strBuilder45);
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder13.insert(1, (java.lang.Object) strBuilder45);
        // The following exception was thrown during execution in test generation
        try {
            char char49 = strBuilder13.charAt(25);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 25");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "0aaaaaaaaachi!" + "'", str46, "0aaaaaaaaachi!");
        org.junit.Assert.assertNotNull(strBuilder47);
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test777");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder6.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer11 = strBuilder10.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.append(stringBuffer11);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        int int25 = strBuilder14.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder14.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder29 = strBuilder14.toStringBuilder();
        java.lang.StringBuilder stringBuilder30 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder12.append(stringBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder31.appendln((int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder31.appendNewLine();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(stringBuffer11);
        org.junit.Assert.assertEquals(stringBuffer11.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(stringBuilder29);
        org.junit.Assert.assertEquals(stringBuilder29.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder30);
        org.junit.Assert.assertEquals(stringBuilder30.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test778");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        boolean boolean23 = strBuilder17.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder26.insert((int) (byte) 0, "hi!");
        java.lang.String str30 = strBuilder29.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher31 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.replaceAll(strMatcher31, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str38 = strBuilder35.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer41 = strBuilder40.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder35.appendln(stringBuffer41);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder33.append(stringBuffer41, (int) (short) 0, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder10.appendln(stringBuffer41, (int) (byte) 0, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder48.append((long) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder48.deleteAll(' ');
        java.lang.Object obj53 = null;
        boolean boolean54 = strBuilder48.equals(obj53);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(stringBuffer41);
        org.junit.Assert.assertEquals(stringBuffer41.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test779");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.Class<?> wildcardClass14 = strArray12.getClass();
        java.lang.String[] strArray19 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str20 = org.apache.commons.lang3.ObjectUtils.min(strArray19);
        java.lang.Class<?> wildcardClass21 = strArray19.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement23 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass21, "hi!");
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray51 = new java.lang.reflect.GenericDeclaration[] { wildcardClass14, wildcardClass21, wildcardClass30, wildcardClass39, wildcardClass48 };
        java.lang.reflect.GenericDeclaration genericDeclaration52 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray51);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "7c49936");
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder54.replaceFirst(' ', '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertNotNull(annotatedElement23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(genericDeclarationArray51);
        org.junit.Assert.assertNotNull(genericDeclaration52);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder57);
    }

    @Test
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test780");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strArray4);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) strArray4);
        boolean boolean9 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray4);
        int int10 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100129473 + "'", int10 == 100129473);
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test781");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.setLength((int) (byte) 35);
        int int22 = strBuilder1.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.setLength(0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 35 + "'", int22 == 35);
        org.junit.Assert.assertNotNull(strBuilder24);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test782");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        char[] charArray25 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray26 = strBuilder10.getChars(charArray25);
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) charArray25);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "51) test782(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray26);
// flaky "12) test782(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertArrayEquals(charArray26, new char[] { 'j', 'a', 'v', 'a', '.', 'l', 'a', 'n', 'g', '.', 'S', 'h', 'o', 'r', 't', '@', '3', '3', '7', 'f', 'b', '1', 'a', '5' });
// flaky "1) test782(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str27 + "' != '" + "4e47fbcf" + "'", str27, "4e47fbcf");
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test783");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        int int24 = strBuilder17.size();
        java.lang.String str25 = strBuilder17.build();
        java.nio.CharBuffer charBuffer26 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder17.append(charBuffer26, (int) (short) 52, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(strBuilder29);
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test784");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder11.appendSeparator(' ', 100);
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder14.replace(strMatcher15, "210c977c", 100, 9, 8);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex > endIndex");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test785");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrMatcher strMatcher20 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder17.replaceAll(strMatcher20, "47f3a974");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.append(false);
        java.io.Reader reader25 = strBuilder24.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        int int29 = strBuilder27.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder27.setNewLineText("hi!");
        boolean boolean33 = strBuilder27.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder27.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder36.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder37.setNewLineText("hi!");
        java.io.Reader reader40 = strBuilder37.asReader();
        java.lang.Readable readable41 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.lang.Readable) reader25, (java.lang.Readable) reader40);
        java.lang.AutoCloseable autoCloseable42 = org.apache.commons.lang3.ObjectUtils.CONST((java.lang.AutoCloseable) reader40);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(reader25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(reader40);
        org.junit.Assert.assertNotNull(readable41);
        org.junit.Assert.assertNotNull(autoCloseable42);
    }

    @Test
    public void test786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test786");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        java.nio.CharBuffer charBuffer14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.append(charBuffer14, (int) (short) 100, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder17.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder17.appendln((float) ' ');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder20);
    }

    @Test
    public void test787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test787");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder11.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrMatcher strMatcher24 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder23.deleteFirst(strMatcher24);
        char[] charArray26 = strBuilder23.toCharArray();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder11.appendln(charArray26, (int) ' ', (-62));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid startIndex: 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertArrayEquals(charArray26, new char[] {});
    }

    @Test
    public void test788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test788");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.reverse();
        boolean boolean15 = strBuilder14.isNotEmpty();
        java.lang.StringBuffer stringBuffer16 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder14.appendln(stringBuffer16, 1, (int) (byte) 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(strBuilder19);
    }

    @Test
    public void test789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test789");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 50);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 50.0f + "'", float1 == 50.0f);
    }

    @Test
    public void test790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test790");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNullText("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder21.append(false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
    }

    @Test
    public void test791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test791");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        java.lang.String str27 = strBuilder22.getNewLineText();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder22.appendln(1.0f);
        org.apache.commons.lang3.text.StrMatcher strMatcher30 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder22.replaceFirst(strMatcher30, "2cbac8c8");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder32);
    }

    @Test
    public void test792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test792");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder4.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder4.append((-1892415942));
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test793");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder1.appendln("0aaaaaaaaachi!");
        java.lang.StringBuffer stringBuffer25 = strBuilder24.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer28 = strBuilder27.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = new org.apache.commons.lang3.text.StrBuilder("");
        int int32 = strBuilder30.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder30.setNewLineText("hi!");
        boolean boolean36 = strBuilder30.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder27.append(strBuilder30);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder30.append(false);
        java.nio.CharBuffer charBuffer40 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder39.append(charBuffer40, (int) (short) 100, 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer25, (java.lang.Object) charBuffer40);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer25);
        org.junit.Assert.assertEquals(stringBuffer25.toString(), "0aaaaaaaaa0aaaaaaaaachi!hi!");
        org.junit.Assert.assertNotNull(stringBuffer28);
        org.junit.Assert.assertEquals(stringBuffer28.toString(), "");
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder43);
    }

    @Test
    public void test794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test794");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(48);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 48 + "'", int1 == 48);
    }

    @Test
    public void test795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test795");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder7.setNullText("47f3a974");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder7.deleteCharAt((int) (short) 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.appendFixedWidthPadLeft(1367086592, (int) 'a', 'a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder18.delete((int) (short) 100, (-44));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex > endIndex");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test796");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        java.lang.Object[] objArray17 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder13.append("71dfb06d", objArray17);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder13.deleteAll(' ');
        boolean boolean21 = strBuilder20.isNotEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test797");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = null;
        boolean boolean9 = strBuilder1.equals(strBuilder8);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.setNewLineText("hi!");
        boolean boolean20 = strBuilder14.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder11.append(strBuilder14);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder14.append(false);
        java.nio.CharBuffer charBuffer24 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder23.append(charBuffer24, (int) (short) 100, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder38.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder39.setNewLineText("hi!");
        java.io.Reader reader42 = strBuilder39.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        boolean boolean50 = strBuilder44.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder44.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder53.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder54.setNewLineText("hi!");
        java.io.Reader reader57 = strBuilder54.asReader();
        java.io.Reader reader58 = org.apache.commons.lang3.ObjectUtils.getIfNull(reader42, reader57);
        int int59 = strBuilder23.readFrom((java.lang.Readable) reader58);
        java.lang.Class<java.io.Reader> readerClass60 = org.apache.commons.lang3.ObjectUtils.getClass(reader58);
        int int61 = strBuilder1.readFrom((java.lang.Readable) reader58);
        org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder1.append((float) 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher64 = null;
        int int66 = strBuilder1.indexOf(strMatcher64, 3);
        java.util.stream.IntStream intStream67 = strBuilder1.chars();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(reader42);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(strBuilder56);
        org.junit.Assert.assertNotNull(reader57);
        org.junit.Assert.assertNotNull(reader58);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertNotNull(readerClass60);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertNotNull(strBuilder63);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + (-1) + "'", int66 == (-1));
        org.junit.Assert.assertNotNull(intStream67);
    }

    @Test
    public void test798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test798");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendPadding(50, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.replaceFirst('4', '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder13.appendln((float) 1035641002);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test799");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder7.replaceFirst("0aaaaaaaaachi!", "a");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder7.setNullText("47f3a974");
        int int13 = strBuilder12.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder12.appendSeparator("3a8425b1", "");
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 25 + "'", int13 == 25);
        org.junit.Assert.assertNotNull(strBuilder16);
    }

    @Test
    public void test800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test800");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        int int18 = strBuilder13.lastIndexOf("0aaaaaaaaachi!", (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher28 = null;
        int int30 = strBuilder26.lastIndexOf(strMatcher28, (int) (byte) 100);
        java.lang.String str32 = strBuilder26.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder20.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder20.setLength((int) (byte) 35);
        int int41 = strBuilder20.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder20.deleteAll('a');
        boolean boolean44 = strBuilder20.isEmpty();
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder13, (java.lang.Object) strBuilder20);
        int int48 = strBuilder20.lastIndexOf('4', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 35 + "'", int41 == 35);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + (-1) + "'", int48 == (-1));
    }

    @Test
    public void test801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test801");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.setLength((int) (byte) 10);
        java.lang.String[] strArray22 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.min(strArray22);
        java.io.Serializable serializable24 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.appendAll((java.lang.constant.ConstantDesc[]) strArray22);
        org.apache.commons.lang3.text.StrMatcher strMatcher26 = null;
        boolean boolean27 = strBuilder15.contains(strMatcher26);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder33.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder33.deleteFirst("");
        int int39 = strBuilder33.indexOf(' ', (int) (byte) 35);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder15.append((java.lang.CharSequence) strBuilder33);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = new org.apache.commons.lang3.text.StrBuilder("");
        int int44 = strBuilder42.lastIndexOf(' ');
        java.util.stream.IntStream intStream45 = strBuilder42.codePoints();
        int int48 = strBuilder42.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder42.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder51.appendln(210414397);
        java.lang.Object obj54 = org.apache.commons.lang3.ObjectUtils.CONST((java.lang.Object) strBuilder51);
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder33, obj54);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + serializable24 + "' != '" + "" + "'", serializable24, "");
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNotNull(intStream45);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + (-1) + "'", int48 == (-1));
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(strBuilder53);
        org.junit.Assert.assertNotNull(obj54);
        org.junit.Assert.assertEquals(obj54.toString(), "4444444444210414397\r\n");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj54), "4444444444210414397\r\n");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj54), "4444444444210414397\r\n");
    }

    @Test
    public void test802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test802");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.setLength((int) (byte) 10);
        java.lang.String[] strArray22 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.min(strArray22);
        java.io.Serializable serializable24 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.appendAll((java.lang.constant.ConstantDesc[]) strArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("7c49936");
        boolean boolean29 = strBuilder28.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder28.appendFixedWidthPadRight((-1), 4, '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        int int37 = strBuilder35.lastIndexOf(' ');
        java.util.stream.IntStream intStream38 = strBuilder35.codePoints();
        int int41 = strBuilder35.lastIndexOf('a', (int) (short) 100);
        boolean boolean43 = strBuilder35.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder35.deleteAll('a');
        java.lang.Object[] objArray47 = new java.lang.Object[] {};
        boolean boolean48 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray47);
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder35.append("0aaaaaaaaachi!", objArray47);
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder49.setLength((int) (byte) 10);
        char[] charArray54 = strBuilder51.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder33.append(charArray54);
        org.apache.commons.lang3.text.StrBuilder strBuilder56 = strBuilder15.insert(4, charArray54);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + serializable24 + "' != '" + "" + "'", serializable24, "");
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(intStream38);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(objArray47);
        org.junit.Assert.assertArrayEquals(objArray47, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(strBuilder49);
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(charArray54);
        org.junit.Assert.assertArrayEquals(charArray54, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertNotNull(strBuilder56);
    }

    @Test
    public void test803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test803");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher3 = null;
        int int5 = strBuilder1.lastIndexOf(strMatcher3, (int) (byte) 100);
        java.lang.String str7 = strBuilder1.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.minimizeCapacity();
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder11, (java.lang.Object) 100L);
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        int int16 = strBuilder11.indexOf(strMatcher14, 25);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
    }

    @Test
    public void test804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test804");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        int int8 = strBuilder6.indexOf(' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder6.indexOf(strMatcher9, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder6.deleteAll("14a6e40d");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test805");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        java.lang.Class<org.apache.commons.lang3.builder.Builder<java.lang.String>> strBuilderClass12 = org.apache.commons.lang3.ObjectUtils.getClass((org.apache.commons.lang3.builder.Builder<java.lang.String>) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendln((int) (short) 35);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilderClass12);
        org.junit.Assert.assertNotNull(strBuilder14);
    }

    @Test
    public void test806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test806");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.appendln("62c04d04");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder18.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder31 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder26.append(stringBuilder31, (int) (short) 0, (int) (short) 0);
        boolean boolean35 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder34);
        strBuilder18.appendTo((java.lang.Appendable) strBuilder34);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder34.appendSeparator(' ', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer42 = strBuilder41.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher43 = null;
        int int45 = strBuilder41.lastIndexOf(strMatcher43, (int) (byte) 100);
        java.lang.String str47 = strBuilder41.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder41.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder50.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder50.clear();
        char[] charArray53 = strBuilder50.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = new org.apache.commons.lang3.text.StrBuilder("");
        int int57 = strBuilder55.lastIndexOf(' ');
        java.util.stream.IntStream intStream58 = strBuilder55.codePoints();
        int int61 = strBuilder55.lastIndexOf('a', (int) (short) 100);
        boolean boolean63 = strBuilder55.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder55.deleteAll('a');
        java.lang.Object[] objArray67 = new java.lang.Object[] {};
        boolean boolean68 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray67);
        org.apache.commons.lang3.text.StrBuilder strBuilder69 = strBuilder55.append("0aaaaaaaaachi!", objArray67);
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder69.setLength((int) (byte) 10);
        char[] charArray74 = strBuilder71.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder75 = strBuilder50.appendln(charArray74);
        org.apache.commons.lang3.text.StrBuilder strBuilder76 = strBuilder39.appendln(charArray74);
        char[] charArray77 = strBuilder1.getChars(charArray74);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(stringBuffer42);
        org.junit.Assert.assertEquals(stringBuffer42.toString(), "");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + (-1) + "'", int45 == (-1));
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(strBuilder50);
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(charArray53);
        org.junit.Assert.assertArrayEquals(charArray53, new char[] {});
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertNotNull(intStream58);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + (-1) + "'", int61 == (-1));
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertNotNull(objArray67);
        org.junit.Assert.assertArrayEquals(objArray67, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(strBuilder69);
        org.junit.Assert.assertNotNull(strBuilder71);
        org.junit.Assert.assertNotNull(charArray74);
        org.junit.Assert.assertArrayEquals(charArray74, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder75);
        org.junit.Assert.assertNotNull(strBuilder76);
        org.junit.Assert.assertNotNull(charArray77);
        org.junit.Assert.assertArrayEquals(charArray77, new char[] { '0', '.', '1', '6', '2', 'c', '0', '4', 'd', '0', '4', 'h', 'i', '!' });
    }

    @Test
    public void test807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test807");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.append('a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence12 = strBuilder9.subSequence((int) '4', 120);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 120");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strBuilder9);
    }

    @Test
    public void test808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test808");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("7c49936", 1, (int) (byte) 1);
        java.lang.String[] strArray31 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str32 = org.apache.commons.lang3.ObjectUtils.min(strArray31);
        java.lang.String str33 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strArray31);
        boolean boolean34 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray31);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder22.appendWithSeparators((java.lang.Object[]) strArray31, "59b28e4");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
    }

    @Test
    public void test809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test809");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        boolean boolean15 = strBuilder13.contains('a');
        boolean boolean16 = strBuilder13.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        int int24 = strBuilder18.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder18.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder18.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = new org.apache.commons.lang3.text.StrBuilder("");
        int int32 = strBuilder30.lastIndexOf(' ');
        java.util.stream.IntStream intStream33 = strBuilder30.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder30.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder30.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher37 = null;
        boolean boolean38 = strBuilder36.contains(strMatcher37);
        java.lang.StringBuilder stringBuilder39 = strBuilder36.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder18.appendln(stringBuilder39);
        java.lang.String str41 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder39);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder13.append(stringBuilder39);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder42.replaceFirst("570dcda4", "48f2458c");
        boolean boolean47 = strBuilder45.contains('4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(intStream33);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(stringBuilder39);
        org.junit.Assert.assertEquals(stringBuilder39.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder40);
// flaky "52) test809(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str41 + "' != '" + "7383ab81" + "'", str41, "7383ab81");
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test810");
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = new org.apache.commons.lang3.text.StrBuilder("");
        int int4 = strBuilder2.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder2.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder2.append(stringBuilder7, (int) (short) 0, (int) (short) 0);
        boolean boolean11 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.append((float) 1752081241);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test811");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder17.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder26.append(strBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder24.appendln(strBuilder38);
        java.lang.String str41 = strBuilder38.leftString(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder38.appendSeparator("4241c77d", (-1146045213));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(strBuilder44);
    }

    @Test
    public void test812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test812");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str22 = strBuilder19.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer25 = strBuilder24.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.appendln(stringBuffer25);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder17.append(stringBuffer25, (int) (short) 0, 0);
        int int32 = strBuilder29.lastIndexOf("572b9b4b", (int) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder29.append('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder34.setNewLineText("6344afcd");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(stringBuffer25);
        org.junit.Assert.assertEquals(stringBuffer25.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strBuilder36);
    }

    @Test
    public void test813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test813");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder17.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder26.append(strBuilder29);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder24.appendln(strBuilder38);
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder39.deleteAll('a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
    }

    @Test
    public void test814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test814");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrMatcher strMatcher5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.replaceAll(strMatcher5, "");
        java.lang.String str9 = strBuilder1.leftString((-1892415942));
        int int11 = strBuilder1.lastIndexOf('#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test815");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer8 = strBuilder7.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher9 = null;
        int int11 = strBuilder7.lastIndexOf(strMatcher9, (int) (byte) 100);
        java.lang.String str13 = strBuilder7.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder1.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder1.replaceFirst("hi!", "");
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder1.appendln((float) 4);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder1.replaceAll("2d58ad39", "3adcb204");
        int int33 = strBuilder30.lastIndexOf("0aaaaaaaaa4", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
    }

    @Test
    public void test816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test816");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        int int7 = strBuilder1.lastIndexOf('a', (int) (short) 100);
        boolean boolean9 = strBuilder1.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.deleteAll('a');
        java.lang.Object[] objArray13 = new java.lang.Object[] {};
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.append("0aaaaaaaaachi!", objArray13);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.setLength((int) (byte) 10);
        java.lang.String[] strArray22 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str23 = org.apache.commons.lang3.ObjectUtils.min(strArray22);
        java.io.Serializable serializable24 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray22);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.appendAll((java.lang.constant.ConstantDesc[]) strArray22);
        boolean boolean26 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray22);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(objArray13);
        org.junit.Assert.assertArrayEquals(objArray13, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + serializable24 + "' != '" + "" + "'", serializable24, "");
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test817");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.mode(strArray4);
        int int7 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 100129473 + "'", int7 == 100129473);
    }

    @Test
    public void test818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test818");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(stringBuilder7);
        int int11 = strBuilder8.indexOf("0", (int) (byte) -1);
        int int14 = strBuilder8.lastIndexOf('a', 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder16.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder16, (java.lang.Object) (short) 0);
        java.lang.String str21 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder16.replaceAll(' ', ' ');
        java.lang.String str25 = strBuilder16.toString();
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder16.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder8.append(strBuilder27);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
// flaky "53) test818(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str21 + "' != '" + "7c49936" + "'", str21, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertNotNull(strBuilder28);
    }

    @Test
    public void test819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test819");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        boolean boolean9 = strBuilder5.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test820");
        java.util.function.Supplier<org.apache.commons.lang3.text.StrBuilder> strBuilderSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<org.apache.commons.lang3.text.StrBuilder>[] strBuilderSupplierArray3 = (java.util.function.Supplier<org.apache.commons.lang3.text.StrBuilder>[]) supplierArray2;
        strBuilderSupplierArray3[0] = strBuilderSupplier0;
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(strBuilderSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(strBuilderSupplierArray3);
        org.junit.Assert.assertArrayEquals(strBuilderSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(strBuilder6);
    }

    @Test
    public void test821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test821");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder6);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
// flaky "54) test821(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "e037154" + "'", str7, "e037154");
    }

    @Test
    public void test822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test822");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        int int12 = strBuilder10.lastIndexOf(' ');
        java.util.stream.IntStream intStream13 = strBuilder10.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder10.minimizeCapacity();
        java.lang.String[] strArray21 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str22 = org.apache.commons.lang3.ObjectUtils.min(strArray21);
        java.lang.Class<?> wildcardClass23 = strArray21.getClass();
        java.lang.String[] strArray28 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.min(strArray28);
        java.lang.Class<?> wildcardClass30 = strArray28.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement32 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass30, "hi!");
        java.lang.String[] strArray37 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str38 = org.apache.commons.lang3.ObjectUtils.min(strArray37);
        java.lang.Class<?> wildcardClass39 = strArray37.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement41 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass39, "hi!");
        java.lang.String[] strArray46 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.min(strArray46);
        java.lang.Class<?> wildcardClass48 = strArray46.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement50 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass48, "hi!");
        java.lang.String[] strArray55 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str56 = org.apache.commons.lang3.ObjectUtils.min(strArray55);
        java.lang.Class<?> wildcardClass57 = strArray55.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement59 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass57, "hi!");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray60 = new java.lang.reflect.GenericDeclaration[] { wildcardClass23, wildcardClass30, wildcardClass39, wildcardClass48, wildcardClass57 };
        java.lang.reflect.GenericDeclaration genericDeclaration61 = org.apache.commons.lang3.ObjectUtils.mode(genericDeclarationArray60);
        org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder16.appendWithSeparators((java.lang.Object[]) genericDeclarationArray60, "7c49936");
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer7, (java.lang.Object) strBuilder16);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(intStream13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(wildcardClass23);
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(annotatedElement32);
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(wildcardClass39);
        org.junit.Assert.assertNotNull(annotatedElement41);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(annotatedElement50);
        org.junit.Assert.assertNotNull(strArray55);
        org.junit.Assert.assertArrayEquals(strArray55, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(wildcardClass57);
        org.junit.Assert.assertNotNull(annotatedElement59);
        org.junit.Assert.assertNotNull(genericDeclarationArray60);
        org.junit.Assert.assertNotNull(genericDeclaration61);
        org.junit.Assert.assertNotNull(strBuilder63);
    }

    @Test
    public void test823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test823");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.append(charBuffer5, (int) (short) 35, 10);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder10.appendFixedWidthPadRight(0, (int) (byte) -1, '#');
        int int15 = strBuilder10.capacity();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 32 + "'", int15 == 32);
    }

    @Test
    public void test824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test824");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strArray4);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) strArray4);
        int int9 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        boolean boolean10 = org.apache.commons.lang3.ObjectUtils.allNull((java.lang.Object[]) strArray4);
        boolean boolean11 = org.apache.commons.lang3.ObjectUtils.allNotNull((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 100129473 + "'", int9 == 100129473);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test825");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendFixedWidthPadLeft(1367086592, (int) (byte) 35, '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = new org.apache.commons.lang3.text.StrBuilder("");
        int int9 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder7.setNewLineText("hi!");
        boolean boolean13 = strBuilder7.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder7.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder16.insert((int) (byte) 0, "hi!");
        boolean boolean21 = strBuilder19.contains('a');
        boolean boolean22 = strBuilder19.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        int int26 = strBuilder24.lastIndexOf(' ');
        java.util.stream.IntStream intStream27 = strBuilder24.codePoints();
        int int30 = strBuilder24.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder24.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder24.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = new org.apache.commons.lang3.text.StrBuilder("");
        int int38 = strBuilder36.lastIndexOf(' ');
        java.util.stream.IntStream intStream39 = strBuilder36.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder36.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder36.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher43 = null;
        boolean boolean44 = strBuilder42.contains(strMatcher43);
        java.lang.StringBuilder stringBuilder45 = strBuilder42.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder24.appendln(stringBuilder45);
        java.lang.String str47 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder45);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder19.append(stringBuilder45);
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder48.replaceFirst("570dcda4", "48f2458c");
        java.lang.StringBuilder stringBuilder52 = strBuilder51.toStringBuilder();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder5.append(stringBuilder52, 50, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(intStream27);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + (-1) + "'", int38 == (-1));
        org.junit.Assert.assertNotNull(intStream39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(stringBuilder45);
        org.junit.Assert.assertEquals(stringBuilder45.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder46);
// flaky "55) test825(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str47 + "' != '" + "52074a7" + "'", str47, "52074a7");
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(stringBuilder52);
        org.junit.Assert.assertEquals(stringBuilder52.toString(), "hi!0.0\r\n");
    }

    @Test
    public void test826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test826");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.deleteFirst('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        boolean boolean14 = strBuilder9.isEmpty();
        boolean boolean16 = strBuilder9.endsWith("0");
        int int19 = strBuilder9.indexOf("7c49936", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder9.append((float) (short) 1);
        boolean boolean22 = strBuilder7.equals((java.lang.Object) strBuilder9);
        int int24 = strBuilder7.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer27 = strBuilder26.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder7.appendln(stringBuffer27);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder7.appendSeparator('#', 4);
        java.io.Reader reader32 = strBuilder7.asReader();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(stringBuffer27);
        org.junit.Assert.assertEquals(stringBuffer27.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(reader32);
    }

    @Test
    public void test827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test827");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        java.lang.StringBuilder stringBuilder17 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder16);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        java.util.stream.IntStream intStream22 = strBuilder19.codePoints();
        int int25 = strBuilder19.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder19.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        java.util.stream.IntStream intStream34 = strBuilder31.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder31.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder31.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher38 = null;
        boolean boolean39 = strBuilder37.contains(strMatcher38);
        java.lang.StringBuilder stringBuilder40 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder19.appendln(stringBuilder40);
        java.lang.String str42 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) stringBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        int int46 = strBuilder44.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer51 = strBuilder50.toStringBuffer();
        org.apache.commons.lang3.text.StrMatcher strMatcher52 = null;
        int int54 = strBuilder50.lastIndexOf(strMatcher52, (int) (byte) 100);
        java.lang.String str56 = strBuilder50.rightString((int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder50.appendSeparator('4', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder44.appendFixedWidthPadRight((java.lang.Object) 0, 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder44.appendPadding((int) (byte) 0, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder40, (java.lang.Object) strBuilder65);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        int int70 = strBuilder68.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = strBuilder68.setNewLineText("hi!");
        boolean boolean74 = strBuilder68.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder68.appendSeparator('a', (int) (short) -1);
        int int79 = strBuilder68.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder68.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder83 = strBuilder68.toStringBuilder();
        java.lang.StringBuilder stringBuilder84 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder83);
        java.lang.StringBuilder[] stringBuilderArray85 = new java.lang.StringBuilder[] { stringBuilder16, stringBuilder40, stringBuilder84 };
        java.lang.StringBuilder stringBuilder86 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray85);
        java.lang.StringBuilder stringBuilder87 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBuilderArray85);
        boolean boolean88 = org.apache.commons.lang3.ObjectUtils.allNull((java.lang.Object[]) stringBuilderArray85);
        int int89 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) stringBuilderArray85);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder17);
        org.junit.Assert.assertEquals(stringBuilder17.toString(), "");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(intStream22);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(intStream34);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(stringBuilder40);
        org.junit.Assert.assertNotNull(strBuilder41);
// flaky "56) test827(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "29f2b79f" + "'", str42, "29f2b79f");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + (-1) + "'", int46 == (-1));
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(stringBuffer51);
        org.junit.Assert.assertEquals(stringBuffer51.toString(), "");
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(strBuilder65);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertNotNull(strBuilder72);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + (-1) + "'", int79 == (-1));
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(stringBuilder83);
        org.junit.Assert.assertEquals(stringBuilder83.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder84);
        org.junit.Assert.assertEquals(stringBuilder84.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilderArray85);
        org.junit.Assert.assertNotNull(stringBuilder86);
        org.junit.Assert.assertEquals(stringBuilder86.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder87);
        org.junit.Assert.assertEquals(stringBuilder87.toString(), "");
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
// flaky "13) test827(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertTrue("'" + int89 + "' != '" + (-162382402) + "'", int89 == (-162382402));
    }

    @Test
    public void test828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test828");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.io.Writer writer16 = strBuilder1.asWriter();
        boolean boolean18 = strBuilder1.endsWith("71dfb06d");
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray21 = strBuilder1.toCharArray((-62), (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -62");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(writer16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test829");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendAll(closeableArray5);
        java.util.function.Supplier<java.lang.String> strSupplier7 = null;
        java.lang.String str8 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) strBuilder6, strSupplier7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        int int12 = strBuilder10.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder10.setNewLineText("hi!");
        boolean boolean16 = strBuilder10.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder10.appendSeparator('a', (int) (short) -1);
        int int21 = strBuilder10.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder10.replaceAll('#', ' ');
        java.io.Writer writer25 = strBuilder10.asWriter();
        boolean boolean26 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strSupplier7, (java.lang.Object) strBuilder10);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray29 = strBuilder10.toCharArray((-62), (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: -62");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(writer25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test830");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (short) 4);
    }

    @Test
    public void test831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test831");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) (short) 0);
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder8.appendln(strBuilder10);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.appendSeparator('a', (int) 'a');
        boolean boolean23 = strBuilder19.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer26 = strBuilder25.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        int int30 = strBuilder28.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder28.setNewLineText("hi!");
        boolean boolean34 = strBuilder28.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder25.append(strBuilder28);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder35.clear();
        boolean boolean38 = strBuilder36.startsWith("0");
        java.lang.String str39 = strBuilder36.getNewLineText();
        boolean boolean40 = strBuilder19.equals(strBuilder36);
        java.lang.String str43 = strBuilder19.substring(10, 1752081241);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "57) test831(org.apache.commons.lang3.ObjectUtilsRandoopTest1)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "7c49936" + "'", str15, "7c49936");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(stringBuffer26);
        org.junit.Assert.assertEquals(stringBuffer26.toString(), "");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest1.test832");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = new org.apache.commons.lang3.text.StrBuilder("");
        int int11 = strBuilder9.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder9.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder9.append(stringBuilder14, (int) (short) 0, (int) (short) 0);
        boolean boolean18 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder17);
        strBuilder1.appendTo((java.lang.Appendable) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNullText("0aaaaaaaaachi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder17.append("26c1f38f");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
    }
}
