package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ObjectUtilsRandoopTest2 {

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
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1001");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.append("39ec2aaa");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.append(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder28.appendSeparator("3746464a", "1d083d45");
        int int33 = strBuilder31.lastIndexOf('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = new org.apache.commons.lang3.text.StrBuilder("");
        int int37 = strBuilder35.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder35.setNewLineText("hi!");
        boolean boolean41 = strBuilder35.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder35.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder44.insert((int) (byte) 0, "hi!");
        java.lang.String str48 = strBuilder47.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher49 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder47.replaceAll(strMatcher49, "");
        int int53 = strBuilder51.indexOf("0aaaaaaaaa2hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder51.deleteAll("hi!");
        int int57 = strBuilder51.indexOf("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder51.appendNull();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder61 = strBuilder31.append((java.lang.CharSequence) strBuilder51, 49, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "1) test1001(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "326cf012" + "'", str15, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 49 + "'", int33 == 49);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "hi!" + "'", str48, "hi!");
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + (-1) + "'", int53 == (-1));
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertNotNull(strBuilder58);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1002");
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
        java.lang.String str21 = strBuilder17.leftString(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer24 = strBuilder23.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        boolean boolean32 = strBuilder26.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder23.append(strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.append(false);
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder35.setLength(0);
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder37.appendln('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder39.appendFixedWidthPadRight(1938255370, (int) (byte) -1, '#');
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder17.append((java.lang.Object) strBuilder43);
        java.nio.CharBuffer charBuffer45 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder43.append(charBuffer45);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder46.appendln((long) (-1483806698));
        java.lang.String str49 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (-1483806698));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(stringBuffer24);
        org.junit.Assert.assertEquals(stringBuffer24.toString(), "");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertNotNull(strBuilder48);
// flaky "2) test1002(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str49 + "' != '" + "981c51c" + "'", str49, "981c51c");
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1003");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.appendFixedWidthPadLeft(10, 0, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder9.append(true);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        int int15 = strBuilder13.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder17.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder18.appendFixedWidthPadLeft(129555140, 35, '4');
        char[] charArray23 = strBuilder18.toCharArray();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder9.appendln(charArray23, (int) (byte) -1, (int) (byte) 97);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Invalid startIndex: -1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(charArray23);
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1004");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("0aaaaaaaaa2hi!");
        int int4 = strBuilder1.indexOf("0aaaaaaaaa2hi!", 32);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1005");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendln((double) 0);
        java.lang.String str7 = strBuilder6.getNullText();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder6.deleteAll("6ca75f57");
        char[] charArray10 = strBuilder6.toCharArray();
        boolean boolean12 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder6, (java.lang.Object) "5366657");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder6.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder6.deleteAll('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder15.appendSeparator('a', (int) (byte) 35);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '0', '.', '0', '\r', '\n' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1006");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder22.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder22, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder22.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer29 = strBuilder22.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder22.appendln('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder1.append((java.lang.CharSequence) strBuilder22);
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder22.appendFixedWidthPadLeft((int) 'a', (int) 'a', '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder22.append((double) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(stringBuffer8);
        org.junit.Assert.assertEquals(stringBuffer8.toString(), "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strTokenizer29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1007");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNullText("0aaaaaaaaa2hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder17.appendln("");
        boolean boolean24 = strBuilder17.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        java.util.stream.IntStream intStream29 = strBuilder26.codePoints();
        int int32 = strBuilder26.lastIndexOf('a', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendPadding((int) (short) 10, '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder26.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder36.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = new org.apache.commons.lang3.text.StrBuilder("");
        int int41 = strBuilder39.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder39.setNewLineText("hi!");
        boolean boolean44 = strBuilder39.isEmpty();
        java.lang.StringBuilder stringBuilder45 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder39.append(stringBuilder45);
        int int49 = strBuilder46.indexOf("0", (int) (byte) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder52 = strBuilder46.replaceFirst(' ', '4');
        org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Appendable) strBuilder37, (java.lang.Object) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder17.appendln((java.lang.Object) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(intStream29);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertNotNull(strBuilder52);
        org.junit.Assert.assertNotNull(strBuilder54);
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1008");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaa2hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.deleteAll("hi!");
        int int23 = strBuilder17.indexOf("a");
        int int26 = strBuilder17.lastIndexOf('#', 53);
        java.lang.Appendable appendable27 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible((java.lang.Appendable) strBuilder17);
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
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(appendable27);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1009");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.append((float) 9);
        org.apache.commons.lang3.text.StrMatcher strMatcher4 = null;
        int int6 = strBuilder1.indexOf(strMatcher4, 0);
        java.lang.String[] strArray12 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.min(strArray12);
        java.lang.String str14 = org.apache.commons.lang3.ObjectUtils.median(strArray12);
        int int15 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray12);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.append("hi!-62aaaaaaa58dd6a90hi!hi!-1.132313009E9hi!hi!32aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.Object[]) strArray12);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 100129473 + "'", int15 == 100129473);
        org.junit.Assert.assertNotNull(strBuilder16);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1010");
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
        java.lang.StringBuilder stringBuilder87 = org.apache.commons.lang3.ObjectUtils.max(stringBuilderArray85);
        java.lang.Object[] objArray88 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible((java.lang.Object[]) stringBuilderArray85);
        java.lang.StringBuilder stringBuilder89 = org.apache.commons.lang3.ObjectUtils.max(stringBuilderArray85);
        boolean boolean90 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) stringBuilderArray85);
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
// flaky "3) test1010(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str42 + "' != '" + "6b6745c7" + "'", str42, "6b6745c7");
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
        org.junit.Assert.assertNotNull(objArray88);
        org.junit.Assert.assertNotNull(stringBuilder89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1011");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream5 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible((java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>) intStream4);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(intBaseStream5);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1012");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer45 = strBuilder44.toStringBuffer();
        char[] charArray52 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder53 = strBuilder44.appendln(charArray52);
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder39, (java.lang.Object) strBuilder53);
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
        org.junit.Assert.assertNotNull(strBuilder40);
// flaky "4) test1012(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str41 + "' != '" + "c7ddd15" + "'", str41, "c7ddd15");
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(stringBuffer45);
        org.junit.Assert.assertEquals(stringBuffer45.toString(), "");
        org.junit.Assert.assertNotNull(charArray52);
        org.junit.Assert.assertArrayEquals(charArray52, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder53);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1013");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder6.appendFixedWidthPadLeft(129555140, 35, '4');
        boolean boolean12 = strBuilder10.endsWith("hi!");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1014");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("326cf012", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.reverse();
        boolean boolean16 = strBuilder14.endsWith("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.append((float) 4);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder18.appendSeparator('4', 66);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder18.appendSeparator('a', (int) (short) 52);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        boolean boolean32 = strBuilder26.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendSeparator('a', (int) (short) -1);
        int int37 = strBuilder26.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder26.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder41 = strBuilder26.toStringBuilder();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder41, (java.lang.Object) true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder24.appendln(stringBuilder41, 8, 20);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: length must be valid");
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(stringBuilder41);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1015");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray4);
        java.lang.Class<java.lang.Object[]> objArrayClass8 = org.apache.commons.lang3.ObjectUtils.getClass((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(objArrayClass8);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1016");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder7.appendWithSeparators((java.lang.Object[]) genericDeclarationArray51, "326cf012");
        int int57 = strBuilder54.lastIndexOf('4', 10);
        org.apache.commons.lang3.text.StrMatcher strMatcher58 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder54.replaceAll(strMatcher58, "7ca7136a");
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = new org.apache.commons.lang3.text.StrBuilder("");
        int int64 = strBuilder62.lastIndexOf(' ');
        java.util.stream.IntStream intStream65 = strBuilder62.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder62.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = strBuilder60.append((java.lang.Object) strBuilder67);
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
        org.junit.Assert.assertNotNull(strBuilder60);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + (-1) + "'", int64 == (-1));
        org.junit.Assert.assertNotNull(intStream65);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder68);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1017");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray4);
        java.lang.String[] strArray7 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(strArray4);
        int int8 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti((java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100129473 + "'", int8 == 100129473);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1018");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.appendNull();
        boolean boolean12 = strBuilder11.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder11.appendSeparator("520adee", "6ca75f57");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder11.deleteFirst("6ca75f57");
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.replaceAll(' ', 'a');
        java.lang.String str22 = strBuilder20.rightString(2);
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder24.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder24, (java.lang.Object) (short) 0);
        java.lang.String str29 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder24);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder24.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder32.replaceAll('4', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder32.deleteFirst("d674617");
        java.lang.StringBuilder stringBuilder38 = strBuilder37.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        int int42 = strBuilder40.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder40.setNewLineText("hi!");
        boolean boolean46 = strBuilder40.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder40.appendSeparator('a', (int) (short) -1);
        int int51 = strBuilder40.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder40.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder55 = strBuilder40.toStringBuilder();
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder55, (java.lang.Object) true);
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = new org.apache.commons.lang3.text.StrBuilder("");
        int int61 = strBuilder59.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder63 = strBuilder59.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder63.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder66 = strBuilder64.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder68 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer69 = strBuilder68.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder66.append(stringBuffer69);
        org.apache.commons.lang3.text.StrBuilder strBuilder72 = new org.apache.commons.lang3.text.StrBuilder("");
        int int74 = strBuilder72.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder76 = strBuilder72.setNewLineText("hi!");
        boolean boolean78 = strBuilder72.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder81 = strBuilder72.appendSeparator('a', (int) (short) -1);
        int int83 = strBuilder72.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder86 = strBuilder72.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder87 = strBuilder72.toStringBuilder();
        java.lang.StringBuilder stringBuilder88 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(stringBuilder87);
        org.apache.commons.lang3.text.StrBuilder strBuilder89 = strBuilder70.append(stringBuilder87);
        java.lang.StringBuilder stringBuilder90 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(stringBuilder55, stringBuilder87);
        int int91 = org.apache.commons.lang3.ObjectUtils.compare(stringBuilder38, stringBuilder90);
        org.apache.commons.lang3.text.StrBuilder strBuilder92 = strBuilder20.append(stringBuilder38);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(strBuilder26);
// flaky "5) test1018(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str29 + "' != '" + "326cf012" + "'", str29, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(stringBuilder38);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strBuilder49);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + (-1) + "'", int51 == (-1));
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertNotNull(stringBuilder55);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + (-1) + "'", int61 == (-1));
        org.junit.Assert.assertNotNull(strBuilder63);
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder66);
        org.junit.Assert.assertNotNull(stringBuffer69);
        org.junit.Assert.assertEquals(stringBuffer69.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + (-1) + "'", int74 == (-1));
        org.junit.Assert.assertNotNull(strBuilder76);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(strBuilder81);
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + (-1) + "'", int83 == (-1));
        org.junit.Assert.assertNotNull(strBuilder86);
        org.junit.Assert.assertNotNull(stringBuilder87);
        org.junit.Assert.assertEquals(stringBuilder87.toString(), "");
        org.junit.Assert.assertNotNull(stringBuilder88);
        org.junit.Assert.assertEquals(stringBuilder88.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder89);
        org.junit.Assert.assertNotNull(stringBuilder90);
        org.junit.Assert.assertTrue("'" + int91 + "' != '" + 31 + "'", int91 == 31);
        org.junit.Assert.assertNotNull(strBuilder92);
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1019");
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
        java.lang.String[] strArray20 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str21 = org.apache.commons.lang3.ObjectUtils.min(strArray20);
        java.io.Serializable serializable22 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray20);
        java.lang.String[] strArray23 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(strArray20);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder15.appendWithSeparators((java.lang.Object[]) strArray20, "326cf012");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder25.insert(9, (long) (byte) 53);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder28.appendSeparator('a', '4');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + serializable22 + "' != '" + "" + "'", serializable22, "");
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1020");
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
        java.util.stream.IntStream intStream25 = strBuilder22.codePoints();
        java.io.Reader reader26 = strBuilder22.asReader();
        org.apache.commons.lang3.text.StrMatcher strMatcher27 = null;
        int int29 = strBuilder22.lastIndexOf(strMatcher27, (int) (short) 52);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "6) test1020(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "326cf012" + "'", str6, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(stringBuffer17);
        org.junit.Assert.assertEquals(stringBuffer17.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(intStream25);
        org.junit.Assert.assertNotNull(reader26);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1021");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("326cf012");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.appendSeparator("");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder8.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder9.deleteFirst('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer14 = strBuilder13.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder11.append(stringBuffer14);
        org.apache.commons.lang3.text.StrMatcher strMatcher16 = null;
        int int17 = strBuilder11.indexOf(strMatcher16);
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer2, (java.lang.Object) strBuilder11);
        int int20 = strBuilder11.lastIndexOf(' ');
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(stringBuffer14);
        org.junit.Assert.assertEquals(stringBuffer14.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1022");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer2 = strBuilder1.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = new org.apache.commons.lang3.text.StrBuilder("");
        int int6 = strBuilder4.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.setNewLineText("hi!");
        boolean boolean10 = strBuilder4.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder4);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.appendNewLine();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder12.insert((int) (short) 0, (long) 1207631638);
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1023");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        boolean boolean14 = strBuilder11.isNotEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder11.replaceAll("d674617", "4820b48c");
        java.util.stream.IntStream intStream18 = strBuilder17.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        boolean boolean26 = strBuilder20.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder20.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder29.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher33 = null;
        boolean boolean34 = strBuilder32.contains(strMatcher33);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder32.appendFixedWidthPadRight((-62), (int) (byte) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder32.appendln("58dd6a90");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = new org.apache.commons.lang3.text.StrBuilder("");
        int int44 = strBuilder42.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder42.setNewLineText("hi!");
        boolean boolean48 = strBuilder42.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder42.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder51.insert((int) (byte) 0, "hi!");
        java.lang.String str55 = strBuilder54.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher56 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder54.replaceAll(strMatcher56, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str63 = strBuilder60.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer66 = strBuilder65.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder60.appendln(stringBuffer66);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder58.append(stringBuffer66, (int) (short) 0, 0);
        int int71 = strBuilder70.capacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder73 = strBuilder70.appendln((double) (-1132313009));
        java.lang.String[] strArray78 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str79 = org.apache.commons.lang3.ObjectUtils.min(strArray78);
        java.lang.String str80 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) strArray78);
        boolean boolean81 = org.apache.commons.lang3.ObjectUtils.anyNull((java.lang.Object[]) strArray78);
        org.apache.commons.lang3.text.StrBuilder strBuilder82 = strBuilder70.appendAll((java.lang.Comparable<java.lang.String>[]) strArray78);
        java.lang.StringBuffer stringBuffer83 = strBuilder70.toStringBuffer();
        java.lang.StringBuffer stringBuffer84 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(stringBuffer83);
        org.apache.commons.lang3.text.StrBuilder strBuilder85 = strBuilder40.append((java.lang.CharSequence) stringBuffer84);
        org.apache.commons.lang3.text.StrBuilder strBuilder88 = strBuilder17.appendln(stringBuffer84, 3, 8);
        org.apache.commons.lang3.text.StrBuilder strBuilder91 = strBuilder17.insert(6, true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(intStream18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "hi!" + "'", str55, "hi!");
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "" + "'", str63, "");
        org.junit.Assert.assertNotNull(stringBuffer66);
        org.junit.Assert.assertEquals(stringBuffer66.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertTrue("'" + int71 + "' != '" + 32 + "'", int71 == 32);
        org.junit.Assert.assertNotNull(strBuilder73);
        org.junit.Assert.assertNotNull(strArray78);
        org.junit.Assert.assertArrayEquals(strArray78, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "" + "'", str79, "");
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(strBuilder82);
        org.junit.Assert.assertNotNull(stringBuffer83);
        org.junit.Assert.assertEquals(stringBuffer83.toString(), "hi!-1.132313009E9hi!hi!");
        org.junit.Assert.assertNotNull(stringBuffer84);
        org.junit.Assert.assertEquals(stringBuffer84.toString(), "hi!-1.132313009E9hi!hi!");
        org.junit.Assert.assertNotNull(strBuilder85);
        org.junit.Assert.assertNotNull(strBuilder88);
        org.junit.Assert.assertNotNull(strBuilder91);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1024");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNullText("0aaaaaaaaa2hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder17.appendln("");
        boolean boolean24 = strBuilder17.isNotEmpty();
        java.util.stream.IntStream intStream25 = strBuilder17.chars();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(intStream25);
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1025");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.append("39ec2aaa");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.append(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder28.appendSeparator("3746464a", "1d083d45");
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = new org.apache.commons.lang3.text.StrBuilder("");
        int int35 = strBuilder33.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder33.setNewLineText("hi!");
        boolean boolean39 = strBuilder33.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder33.appendSeparator('a', (int) (short) -1);
        java.lang.String str45 = strBuilder42.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = strBuilder42.append("hi!");
        boolean boolean48 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) strBuilder31, (java.lang.Object) strBuilder42);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "7) test1025(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "326cf012" + "'", str15, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + (-1) + "'", int35 == (-1));
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(strBuilder47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1026");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = new org.apache.commons.lang3.text.StrBuilder();
        java.lang.String[] strArray5 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.min(strArray5);
        java.io.Serializable serializable7 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray5);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder0.appendWithSeparators((java.lang.Object[]) strArray5, "4820b48c");
        boolean boolean11 = strBuilder0.endsWith("354e009b");
        java.io.Writer writer12 = strBuilder0.asWriter();
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + serializable7 + "' != '" + "" + "'", serializable7, "");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(writer12);
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1027");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.deleteAll('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer12 = strBuilder11.toStringBuffer();
        char[] charArray19 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder11.appendln(charArray19);
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder1.append(charArray19);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(stringBuffer12);
        org.junit.Assert.assertEquals(stringBuffer12.toString(), "");
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder21);
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1028");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        boolean boolean12 = strBuilder11.isEmpty();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1029");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.appendNull();
        boolean boolean12 = strBuilder11.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder11.appendSeparator("520adee", "6ca75f57");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder11.deleteFirst("6ca75f57");
        java.lang.StringBuffer stringBuffer18 = strBuilder11.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.appendFixedWidthPadRight(35, 35, '4');
        org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer18, (java.lang.Object) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(stringBuffer18);
        org.junit.Assert.assertNotNull(strBuilder24);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1030");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.replaceAll(' ', ' ');
        java.lang.String str10 = strBuilder1.toString();
        char[] charArray11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendln(charArray11, 4, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder14.replaceFirst("1d083d45", "308df304");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder17.reverse();
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder20.setNewLineText("hi!");
        boolean boolean26 = strBuilder20.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder20.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder20.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = new org.apache.commons.lang3.text.StrBuilder("");
        int int36 = strBuilder34.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder34.setNewLineText("hi!");
        boolean boolean40 = strBuilder34.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder34.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder43.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder44.setNewLineText("hi!");
        java.io.Reader reader47 = strBuilder44.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder44.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder32.append((java.lang.CharSequence) strBuilder48);
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = new org.apache.commons.lang3.text.StrBuilder("");
        int int53 = strBuilder51.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder55 = strBuilder51.setNewLineText("hi!");
        boolean boolean57 = strBuilder51.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder51.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrMatcher strMatcher61 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder62 = strBuilder60.deleteFirst(strMatcher61);
        char[] charArray63 = strBuilder60.toCharArray();
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder32.append(charArray63);
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = strBuilder17.appendln(charArray63);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "8) test1030(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "326cf012" + "'", str6, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertNotNull(reader47);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder49);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + (-1) + "'", int53 == (-1));
        org.junit.Assert.assertNotNull(strBuilder55);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(strBuilder60);
        org.junit.Assert.assertNotNull(strBuilder62);
        org.junit.Assert.assertNotNull(charArray63);
        org.junit.Assert.assertArrayEquals(charArray63, new char[] {});
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder65);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1031");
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
        int int30 = strBuilder29.capacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder29.appendln((double) (-1132313009));
        int int33 = strBuilder32.capacity();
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 32 + "'", int30 == 32);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 32 + "'", int33 == 32);
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1032");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        int int24 = strBuilder18.lastIndexOf('a', (int) (short) 100);
        boolean boolean26 = strBuilder18.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder18.deleteAll(' ');
        boolean boolean29 = strBuilder1.equals(strBuilder18);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = new org.apache.commons.lang3.text.StrBuilder("");
        int int33 = strBuilder31.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder31.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder35.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder35.deleteFirst("");
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder40.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder40, (java.lang.Object) (short) 0);
        java.lang.String str45 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder40.replaceFirst("0", "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder49 = strBuilder38.appendln(strBuilder40);
        char[] charArray55 = new char[] { '4', '4', ' ', '4', ' ' };
        char[] charArray56 = strBuilder40.getChars(charArray55);
        org.apache.commons.lang3.text.StrBuilder strBuilder57 = strBuilder18.append(charArray55);
        char[] charArray59 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(charArray55, "520adee");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder42);
// flaky "9) test1032(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str45 + "' != '" + "326cf012" + "'", str45, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder49);
        org.junit.Assert.assertNotNull(charArray55);
        org.junit.Assert.assertArrayEquals(charArray55, new char[] { '4', '4', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray56);
        org.junit.Assert.assertNotNull(strBuilder57);
        org.junit.Assert.assertNotNull(charArray59);
        org.junit.Assert.assertArrayEquals(charArray59, new char[] { '4', '4', ' ', '4', ' ' });
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1033");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = new org.apache.commons.lang3.text.StrBuilder();
        java.lang.String[] strArray5 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.min(strArray5);
        java.io.Serializable serializable7 = org.apache.commons.lang3.ObjectUtils.mode((java.io.Serializable[]) strArray5);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder0.appendWithSeparators((java.lang.Object[]) strArray5, "4820b48c");
        org.apache.commons.lang3.text.StrMatcher strMatcher10 = null;
        boolean boolean11 = strBuilder0.contains(strMatcher10);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + serializable7 + "' != '" + "" + "'", serializable7, "");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1034");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder8.replaceFirst("hi!", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.minimizeCapacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder8.append(false);
        java.lang.String str15 = strBuilder8.toString();
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder17.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder17, (java.lang.Object) (short) 0);
        java.lang.String str22 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder17);
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder17.replaceAll(' ', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher26 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder17.replaceAll(strMatcher26, "hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder28.appendFixedWidthPadLeft((int) '4', (int) (short) 10, 'a');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder8.append(strBuilder32, 1546641258, (-1483806698));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex must be valid");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "\r\nfalse" + "'", str15, "\r\nfalse");
        org.junit.Assert.assertNotNull(strBuilder19);
// flaky "10) test1034(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str22 + "' != '" + "326cf012" + "'", str22, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder32);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1035");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        java.util.function.Supplier[] supplierArray10 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.constant.ConstantDesc>[] constantDescSupplierArray11 = (java.util.function.Supplier<java.lang.constant.ConstantDesc>[]) supplierArray10;
        java.lang.constant.ConstantDesc constantDesc12 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(constantDescSupplierArray11);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder5.appendFixedWidthPadRight((java.lang.Object) constantDescSupplierArray11, 32, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        boolean boolean23 = strBuilder17.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        int int30 = strBuilder26.indexOf('a', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder15.appendln(strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder15.appendln((float) 24);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder15.appendln((int) (byte) 53);
        java.lang.String str37 = strBuilder35.substring(26);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(supplierArray10);
        org.junit.Assert.assertArrayEquals(supplierArray10, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(constantDescSupplierArray11);
        org.junit.Assert.assertArrayEquals(constantDescSupplierArray11, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(constantDesc12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1036");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaa2hi!");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = strBuilder40.appendSeparator("1d083d45");
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder42.appendSeparator("", (int) (byte) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder45.appendNull();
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
        org.junit.Assert.assertNotNull(strBuilder42);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertNotNull(strBuilder46);
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1037");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder5.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder5.deleteFirst("");
        java.util.function.Supplier[] supplierArray10 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.constant.ConstantDesc>[] constantDescSupplierArray11 = (java.util.function.Supplier<java.lang.constant.ConstantDesc>[]) supplierArray10;
        java.lang.constant.ConstantDesc constantDesc12 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(constantDescSupplierArray11);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder5.appendFixedWidthPadRight((java.lang.Object) constantDescSupplierArray11, 32, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        int int19 = strBuilder17.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.setNewLineText("hi!");
        boolean boolean23 = strBuilder17.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder26.clear();
        int int30 = strBuilder26.indexOf('a', 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder15.appendln(strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder15.appendln((float) 24);
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder15.deleteFirst('\r');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(supplierArray10);
        org.junit.Assert.assertArrayEquals(supplierArray10, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(constantDescSupplierArray11);
        org.junit.Assert.assertArrayEquals(constantDescSupplierArray11, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(constantDesc12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder27);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertNotNull(strBuilder35);
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1038");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        java.lang.String str13 = strBuilder10.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder10.append(true);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.append((float) (byte) 10);
        java.lang.String str19 = strBuilder17.leftString((int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1039");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        java.lang.String str14 = strBuilder13.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher15 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.replaceAll(strMatcher15, "");
        int int19 = strBuilder17.indexOf("0aaaaaaaaa2hi!");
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
        boolean boolean41 = strBuilder21.isNotEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1040");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.median(strArray4);
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.median(strArray4);
        boolean boolean8 = org.apache.commons.lang3.ObjectUtils.anyNotNull((java.lang.Object[]) strArray4);
        java.lang.String[] strArray10 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strArray4, "6ca75f57");
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "hi!", "", "" });
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1041");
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
        int int23 = strBuilder21.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder25 = strBuilder21.setNewLineText("hi!");
        boolean boolean27 = strBuilder21.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder21.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder30.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher34 = null;
        boolean boolean35 = strBuilder33.contains(strMatcher34);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder33.appendSeparator('#', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder17.append(strBuilder38);
        java.io.Writer writer40 = strBuilder17.asWriter();
        java.lang.Class<java.io.Closeable> closeableClass41 = org.apache.commons.lang3.ObjectUtils.getClass((java.io.Closeable) writer40);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertNotNull(strBuilder25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(writer40);
        org.junit.Assert.assertNotNull(closeableClass41);
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1042");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.replaceAll("39d55385", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder1.appendPadding((-1359359754), '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder14.appendln((float) (-49));
        java.lang.StringBuilder stringBuilder17 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder14.append(stringBuilder17);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder18);
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1043");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("67206a2f");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder3.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder3, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder3.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer10 = strBuilder3.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.append(strBuilder3);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.deleteAll("6f4db687");
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strTokenizer10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1044");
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
        int int30 = strBuilder29.capacity();
        org.apache.commons.lang3.text.StrBuilder strBuilder32 = strBuilder29.appendln((double) (-1132313009));
        int int33 = strBuilder32.length();
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder32.appendSeparator(' ', 'a');
        org.apache.commons.lang3.text.StrMatcher strMatcher37 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder36.replaceFirst(strMatcher37, "  aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        int int42 = strBuilder39.indexOf('g', (int) (byte) 97);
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 32 + "'", int30 == 32);
        org.junit.Assert.assertNotNull(strBuilder32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 20 + "'", int33 == 20);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1045");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = new org.apache.commons.lang3.text.StrBuilder("");
        int int21 = strBuilder19.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder19.setNewLineText("hi!");
        boolean boolean25 = strBuilder19.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder19.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder28.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder31 = strBuilder29.setNewLineText("hi!");
        java.io.Reader reader32 = strBuilder29.asReader();
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = new org.apache.commons.lang3.text.StrBuilder("");
        int int36 = strBuilder34.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder34.setNewLineText("hi!");
        boolean boolean40 = strBuilder34.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder34.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder43.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder44.setNewLineText("hi!");
        java.io.Reader reader47 = strBuilder44.asReader();
        java.io.Reader reader48 = org.apache.commons.lang3.ObjectUtils.getIfNull(reader32, reader47);
        int int49 = strBuilder13.readFrom((java.lang.Readable) reader48);
        java.lang.Class<java.io.Reader> readerClass50 = org.apache.commons.lang3.ObjectUtils.getClass(reader48);
        java.lang.Class<java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>> wildcardClassOfFieldClass51 = org.apache.commons.lang3.ObjectUtils.getClass((java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>) readerClass50);
        java.lang.String[] strArray56 = new java.lang.String[] { "", "hi!", "", "" };
        java.lang.String str57 = org.apache.commons.lang3.ObjectUtils.min(strArray56);
        java.lang.Class<?> wildcardClass58 = strArray56.getClass();
        java.lang.reflect.AnnotatedElement annotatedElement60 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.reflect.AnnotatedElement) wildcardClass58, "hi!");
        java.lang.Class<?> wildcardClass61 = org.apache.commons.lang3.ObjectUtils.CONST(wildcardClass58);
        java.lang.constant.Constable constable62 = org.apache.commons.lang3.ObjectUtils.getIfNull((java.lang.constant.Constable) readerClass50, (java.lang.constant.Constable) wildcardClass61);
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField64 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>>) readerClass50, "981c51c");
        org.junit.Assert.assertNotNull(stringBuffer2);
        org.junit.Assert.assertEquals(stringBuffer2.toString(), "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertNotNull(strBuilder31);
        org.junit.Assert.assertNotNull(reader32);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertNotNull(reader47);
        org.junit.Assert.assertNotNull(reader48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(readerClass50);
        org.junit.Assert.assertNotNull(wildcardClassOfFieldClass51);
        org.junit.Assert.assertNotNull(strArray56);
        org.junit.Assert.assertArrayEquals(strArray56, new java.lang.String[] { "", "hi!", "", "" });
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "" + "'", str57, "");
        org.junit.Assert.assertNotNull(wildcardClass58);
        org.junit.Assert.assertNotNull(annotatedElement60);
        org.junit.Assert.assertNotNull(wildcardClass61);
        org.junit.Assert.assertNotNull(constable62);
        org.junit.Assert.assertNotNull(wildcardClassOfField64);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1046");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((-26));
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) -26 + "'", short1 == (short) -26);
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1047");
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = new org.apache.commons.lang3.text.StrBuilder("");
        int int4 = strBuilder2.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder2.setNewLineText("hi!");
        java.lang.StringBuilder stringBuilder7 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder2.append(stringBuilder7, (int) (short) 0, (int) (short) 0);
        boolean boolean11 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0d, (java.lang.Object) strBuilder10);
        int int14 = strBuilder10.lastIndexOf("570dcda4", (int) '4');
        boolean boolean16 = strBuilder10.contains('g');
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1048");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder1.replaceAll("39d55385", "##4aa4\r\n");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.append("6f4db687");
        int int14 = strBuilder11.length();
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1049");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        int int12 = strBuilder1.lastIndexOf("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder1.replaceAll('#', ' ');
        java.lang.StringBuilder stringBuilder16 = strBuilder1.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = new org.apache.commons.lang3.text.StrBuilder("");
        int int20 = strBuilder18.lastIndexOf(' ');
        java.util.stream.IntStream intStream21 = strBuilder18.codePoints();
        int int24 = strBuilder18.lastIndexOf('a', (int) (short) 100);
        boolean boolean26 = strBuilder18.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder18.deleteAll(' ');
        boolean boolean29 = strBuilder1.equals(strBuilder18);
        org.apache.commons.lang3.text.StrMatcher strMatcher30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder1.replace(strMatcher30, "44721e97", 97, 13, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: startIndex > endIndex");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(stringBuilder16);
        org.junit.Assert.assertEquals(stringBuilder16.toString(), "");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(intStream21);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1050");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        java.util.stream.IntStream intStream4 = strBuilder1.codePoints();
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] {};
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = strBuilder1.appendAll(closeableArray5);
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.setNullText("308df304");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.append(charBuffer14, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder17.deleteAll('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder21 = strBuilder17.appendln('4');
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = new org.apache.commons.lang3.text.StrBuilder("");
        int int25 = strBuilder23.lastIndexOf(' ');
        java.util.stream.IntStream intStream26 = strBuilder23.codePoints();
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder23.appendln((double) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = strBuilder23.minimizeCapacity();
        org.apache.commons.lang3.text.StrMatcher strMatcher30 = null;
        boolean boolean31 = strBuilder29.contains(strMatcher30);
        java.lang.StringBuilder stringBuilder32 = strBuilder29.toStringBuilder();
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder21.appendFixedWidthPadRight((java.lang.Object) stringBuilder32, 1, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder36 = strBuilder35.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder39 = strBuilder8.appendFixedWidthPadLeft((java.lang.Object) strBuilder35, (int) (short) 52, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder35.setNewLineText("5a8032d4");
        java.lang.StringBuilder[][] stringBuilderArray42 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder35.appendAll(stringBuilderArray42);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder43.appendSeparator('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder47 = new org.apache.commons.lang3.text.StrBuilder("");
        int int49 = strBuilder47.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder47.setNewLineText("hi!");
        boolean boolean52 = strBuilder47.isEmpty();
        boolean boolean54 = strBuilder47.endsWith("0");
        int int57 = strBuilder47.indexOf("326cf012", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder59 = strBuilder47.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = strBuilder47.reverse();
        boolean boolean62 = strBuilder60.endsWith("a");
        org.apache.commons.lang3.text.StrBuilder strBuilder64 = strBuilder60.append((float) 4);
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder64.appendSeparator('4', 66);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder64.appendSeparator('a', (int) (short) 52);
        org.apache.commons.lang3.text.StrBuilder strBuilder71 = strBuilder43.appendln((java.lang.Object) (short) 52);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder21);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(intStream26);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertNotNull(strBuilder29);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(stringBuilder32);
        org.junit.Assert.assertEquals(stringBuilder32.toString(), "0.0\r\n");
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertNotNull(strBuilder36);
        org.junit.Assert.assertNotNull(strBuilder39);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertNotNull(strBuilder59);
        org.junit.Assert.assertNotNull(strBuilder60);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(strBuilder64);
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertNotNull(strBuilder71);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1051");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.appendNull();
        boolean boolean12 = strBuilder11.isEmpty();
        java.lang.String str13 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "0" + "'", str13, "0");
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1052");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator('4', (int) 'a');
        java.nio.CharBuffer charBuffer5 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder4.append(charBuffer5, (int) '4', (int) (short) 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder8.deleteAll('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder8.appendln('4');
        int int13 = strBuilder8.size();
        int int15 = strBuilder8.indexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder8.trim();
        java.util.stream.IntStream intStream17 = strBuilder8.chars();
        org.junit.Assert.assertNotNull(strBuilder4);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(intStream17);
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1053");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder22.appendln("326cf012", 1, (int) (byte) 1);
        java.lang.String str27 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) strBuilder26);
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.appendSeparator("hi!", (int) (short) 0);
        java.lang.String str31 = strBuilder30.toString();
        int int33 = strBuilder30.lastIndexOf('a');
        java.lang.String str34 = strBuilder30.getNewLineText();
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
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "0aaaaaaaaa2hi!" + "'", str27, "0aaaaaaaaa2hi!");
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "0aaaaaaaaa2hi!" + "'", str31, "0aaaaaaaaa2hi!");
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 9 + "'", int33 == 9);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1054");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder9.appendNull();
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.appendSeparator('4');
        org.apache.commons.lang3.text.StrMatcher strMatcher13 = null;
        int int15 = strBuilder10.lastIndexOf(strMatcher13, 1546641258);
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder10.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = new org.apache.commons.lang3.text.StrBuilder("");
        int int22 = strBuilder20.lastIndexOf(' ');
        java.util.stream.IntStream intStream23 = strBuilder20.codePoints();
        int int26 = strBuilder20.lastIndexOf('a', (int) (short) 100);
        boolean boolean28 = strBuilder20.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder20.deleteAll('a');
        java.lang.Object[] objArray32 = new java.lang.Object[] {};
        boolean boolean33 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray32);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder20.append("0aaaaaaaaa2hi!", objArray32);
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder10, (java.lang.Object) "0aaaaaaaaa2hi!");
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "11) test1054(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "326cf012" + "'", str6, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(intStream23);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(objArray32);
        org.junit.Assert.assertArrayEquals(objArray32, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(strBuilder34);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1055");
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
        boolean boolean32 = strBuilder24.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder24.deleteAll('a');
        java.lang.Object[] objArray36 = new java.lang.Object[] {};
        boolean boolean37 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray36);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder24.append("0aaaaaaaaa2hi!", objArray36);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder38.setLength((int) (byte) 10);
        char[] charArray43 = strBuilder40.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder40.appendln('a');
        boolean boolean46 = strBuilder9.equals(strBuilder40);
        org.apache.commons.lang3.text.StrBuilder strBuilder48 = strBuilder9.appendln('#');
        org.apache.commons.lang3.text.StrBuilder strBuilder50 = strBuilder48.setLength((int) (byte) 97);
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(objArray36);
        org.junit.Assert.assertArrayEquals(objArray36, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(strBuilder48);
        org.junit.Assert.assertNotNull(strBuilder50);
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1056");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder11 = strBuilder10.clear();
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder11.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.replaceAll(strMatcher14, "0aaaaaaaaa0.00aaaaaaaaa2hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder13.appendNull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder11);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1057");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("326cf012", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        boolean boolean14 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) strBuilder13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1058");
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
        java.util.stream.IntStream intStream20 = strBuilder13.chars();
        java.lang.String str21 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder13);
        int int24 = strBuilder13.indexOf("4212e970", (-1));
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
        org.junit.Assert.assertNotNull(intStream20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "0" + "'", str21, "0");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1059");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder23 = strBuilder19.appendNewLine();
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder19.insert(3, (float) (-244945047));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
// flaky "12) test1059(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "326cf012" + "'", str15, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder23);
        org.junit.Assert.assertNotNull(strBuilder26);
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1060");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder7 = strBuilder1.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer8 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendln('a');
        java.lang.String str12 = strBuilder1.substring((int) (short) 0);
        java.io.Writer writer13 = strBuilder1.asWriter();
        java.util.function.Supplier<java.lang.String> strSupplier14 = null;
        java.lang.String str15 = org.apache.commons.lang3.ObjectUtils.toString((java.io.Closeable) writer13, strSupplier14);
        org.junit.Assert.assertNotNull(strBuilder3);
        org.junit.Assert.assertNotNull(strBuilder7);
        org.junit.Assert.assertNotNull(strTokenizer8);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(writer13);
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1061");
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
        boolean boolean32 = strBuilder24.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder24.deleteAll('a');
        java.lang.Object[] objArray36 = new java.lang.Object[] {};
        boolean boolean37 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray36);
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder24.append("0aaaaaaaaa2hi!", objArray36);
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder38.setLength((int) (byte) 10);
        char[] charArray43 = strBuilder40.toCharArray(9, 48);
        org.apache.commons.lang3.text.StrBuilder strBuilder45 = strBuilder40.appendln('a');
        boolean boolean46 = strBuilder9.equals(strBuilder40);
        java.lang.String str47 = strBuilder9.getNewLineText();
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
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(objArray36);
        org.junit.Assert.assertArrayEquals(objArray36, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] { 'a' });
        org.junit.Assert.assertNotNull(strBuilder45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNull(str47);
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1062");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str4 = strBuilder1.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder6 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer7 = strBuilder6.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder8 = strBuilder1.appendln(stringBuffer7);
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst('a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.appendln(strBuilder12);
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder13.replaceFirst(strMatcher14, "bf9dd7c");
        org.apache.commons.lang3.text.StrBuilder strBuilder18 = strBuilder16.deleteFirst("70dce08b");
        java.util.stream.IntStream intStream19 = strBuilder18.chars();
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(stringBuffer7);
        org.junit.Assert.assertEquals(stringBuffer7.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder8);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertNotNull(strBuilder18);
        org.junit.Assert.assertNotNull(intStream19);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1063");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.appendPadding((int) (short) 35, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.appendSeparator("2b6141e6", "6b6745c7");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1064");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder3 = strBuilder1.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder1, (java.lang.Object) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) strBuilder1);
        org.apache.commons.lang3.text.StrBuilder strBuilder9 = strBuilder1.insert((int) (short) 10, 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder9.replaceAll('4', 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = strBuilder12.setCharAt(10, ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder15.appendln('4');
        java.lang.String str18 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder3);
// flaky "13) test1064(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "326cf012" + "'", str6, "326cf012");
        org.junit.Assert.assertNotNull(strBuilder9);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder15);
        org.junit.Assert.assertNotNull(strBuilder17);
// flaky "1) test1064(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str18 + "' != '" + "7b63e5a5" + "'", str18, "7b63e5a5");
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1065");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        int int18 = strBuilder13.lastIndexOf("0aaaaaaaaa2hi!", (int) (short) 0);
        org.apache.commons.lang3.text.StrMatcher strMatcher19 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder20 = strBuilder13.deleteFirst(strMatcher19);
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder13.appendSeparator('#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(strBuilder20);
        org.junit.Assert.assertNotNull(strBuilder22);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1066");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.insert((int) (short) 0, 10L);
        org.apache.commons.lang3.text.StrBuilder strBuilder16 = strBuilder1.appendSeparator('4', ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher17 = null;
        int int18 = strBuilder1.indexOf(strMatcher17);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder16);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1067");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder1.appendln((-62.0d));
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = new org.apache.commons.lang3.text.StrBuilder("");
        int int16 = strBuilder14.lastIndexOf(' ');
        java.util.stream.IntStream intStream17 = strBuilder14.codePoints();
        int int20 = strBuilder14.lastIndexOf('a', (int) (short) 100);
        boolean boolean22 = strBuilder14.contains("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder14.deleteAll('a');
        java.lang.Object[] objArray26 = new java.lang.Object[] {};
        boolean boolean27 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray26);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = strBuilder14.append("0aaaaaaaaa2hi!", objArray26);
        java.util.function.Supplier<java.lang.String> strSupplier29 = null;
        java.lang.String str30 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Cloneable) objArray26, strSupplier29);
        boolean boolean31 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray26);
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder1.appendWithSeparators(objArray26, "3c4c343c");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(intStream17);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(objArray26);
        org.junit.Assert.assertArrayEquals(objArray26, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(strBuilder28);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(strBuilder33);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1068");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder10.insert((int) (byte) 0, "hi!");
        org.apache.commons.lang3.text.StrMatcher strMatcher14 = null;
        boolean boolean15 = strBuilder13.contains(strMatcher14);
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer18 = strBuilder17.toStringBuffer();
        char[] charArray25 = new char[] { '#', '#', '4', 'a', 'a', '4' };
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder17.appendln(charArray25);
        org.apache.commons.lang3.text.StrBuilder strBuilder28 = new org.apache.commons.lang3.text.StrBuilder("");
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder28.deleteFirst('a');
        org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder28, (java.lang.Object) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder34 = strBuilder28.appendSeparator(' ');
        org.apache.commons.lang3.text.StrTokenizer strTokenizer35 = strBuilder28.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder37 = strBuilder17.appendWithSeparators((java.util.Iterator<java.lang.String>) strTokenizer35, "12318b0f");
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder17.replaceFirst('4', ' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder41 = strBuilder13.appendln((java.lang.Object) ' ');
        org.apache.commons.lang3.text.StrMatcher strMatcher42 = null;
        int int43 = strBuilder13.lastIndexOf(strMatcher42);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(stringBuffer18);
        org.junit.Assert.assertEquals(stringBuffer18.toString(), "");
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '#', '#', '4', 'a', 'a', '4' });
        org.junit.Assert.assertNotNull(strBuilder26);
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertNotNull(strBuilder34);
        org.junit.Assert.assertNotNull(strTokenizer35);
        org.junit.Assert.assertNotNull(strBuilder37);
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertNotNull(strBuilder41);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + (-1) + "'", int43 == (-1));
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1069");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean7 = strBuilder1.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder10 = strBuilder1.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrMatcher strMatcher11 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder12 = strBuilder10.deleteFirst(strMatcher11);
        org.apache.commons.lang3.text.StrBuilder strBuilder14 = strBuilder10.setNewLineText("6ca75f57");
        org.apache.commons.lang3.text.StrBuilder strBuilder17 = strBuilder10.insert((int) (short) 0, 31);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strBuilder10);
        org.junit.Assert.assertNotNull(strBuilder12);
        org.junit.Assert.assertNotNull(strBuilder14);
        org.junit.Assert.assertNotNull(strBuilder17);
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1070");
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
        org.apache.commons.lang3.text.StrMatcher strMatcher25 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder27 = strBuilder24.replaceAll(strMatcher25, "28c4a5d3");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(intStream4);
        org.junit.Assert.assertNotNull(strBuilder6);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertNotNull(strBuilder17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertNotNull(strBuilder27);
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1071");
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
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = strBuilder1.setNewLineText("4820b48c");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer27 = strBuilder1.asTokenizer();
        org.apache.commons.lang3.text.StrBuilder strBuilder29 = new org.apache.commons.lang3.text.StrBuilder("");
        int int31 = strBuilder29.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder33 = strBuilder29.setNewLineText("hi!");
        boolean boolean35 = strBuilder29.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder38 = strBuilder29.appendSeparator('a', (int) (short) -1);
        java.lang.String str41 = strBuilder38.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder43 = strBuilder38.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder44 = strBuilder43.reverse();
        boolean boolean45 = strBuilder1.equalsIgnoreCase(strBuilder44);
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
        org.junit.Assert.assertNotNull(strTokenizer27);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(strBuilder33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(strBuilder38);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(strBuilder43);
        org.junit.Assert.assertNotNull(strBuilder44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1072");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("0");
        org.apache.commons.lang3.text.StrBuilder strBuilder4 = strBuilder1.appendSeparator("59b28e4", (-62));
        // The following exception was thrown during execution in test generation
        try {
            char char6 = strBuilder1.charAt(100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: String index out of range: 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strBuilder4);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1073");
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
        int int25 = strBuilder9.indexOf("4212e970", (int) (short) 1);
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
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1074");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder("");
        int int3 = strBuilder1.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder5 = strBuilder1.setNewLineText("hi!");
        boolean boolean6 = strBuilder1.isEmpty();
        boolean boolean8 = strBuilder1.endsWith("0");
        int int11 = strBuilder1.indexOf("326cf012", (int) 'a');
        org.apache.commons.lang3.text.StrBuilder strBuilder13 = strBuilder1.append((float) (short) 1);
        org.apache.commons.lang3.text.StrBuilder strBuilder15 = new org.apache.commons.lang3.text.StrBuilder("");
        int int17 = strBuilder15.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder19 = strBuilder15.setNewLineText("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder22 = strBuilder19.replaceAll(' ', 'a');
        java.nio.CharBuffer charBuffer23 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder24 = strBuilder19.append(charBuffer23);
        org.apache.commons.lang3.text.StrBuilder strBuilder26 = new org.apache.commons.lang3.text.StrBuilder("");
        int int28 = strBuilder26.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder30 = strBuilder26.setNewLineText("hi!");
        boolean boolean32 = strBuilder26.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder35 = strBuilder26.appendSeparator('a', (int) (short) -1);
        java.lang.String str38 = strBuilder35.midString((int) '#', (int) '4');
        org.apache.commons.lang3.text.StrBuilder strBuilder40 = strBuilder35.append("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder42 = new org.apache.commons.lang3.text.StrBuilder("");
        int int44 = strBuilder42.lastIndexOf(' ');
        org.apache.commons.lang3.text.StrBuilder strBuilder46 = strBuilder42.setNewLineText("hi!");
        boolean boolean48 = strBuilder42.startsWith("hi!");
        org.apache.commons.lang3.text.StrBuilder strBuilder51 = strBuilder42.appendSeparator('a', (int) (short) -1);
        org.apache.commons.lang3.text.StrBuilder strBuilder54 = strBuilder51.insert((int) (byte) 0, "hi!");
        java.lang.String str55 = strBuilder54.toString();
        org.apache.commons.lang3.text.StrMatcher strMatcher56 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder58 = strBuilder54.replaceAll(strMatcher56, "");
        org.apache.commons.lang3.text.StrBuilder strBuilder60 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.String str63 = strBuilder60.midString(100, 100);
        org.apache.commons.lang3.text.StrBuilder strBuilder65 = new org.apache.commons.lang3.text.StrBuilder("");
        java.lang.StringBuffer stringBuffer66 = strBuilder65.toStringBuffer();
        org.apache.commons.lang3.text.StrBuilder strBuilder67 = strBuilder60.appendln(stringBuffer66);
        org.apache.commons.lang3.text.StrBuilder strBuilder70 = strBuilder58.append(stringBuffer66, (int) (short) 0, 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder73 = strBuilder35.appendln(stringBuffer66, (int) (byte) 0, (int) (short) 0);
        org.apache.commons.lang3.text.StrBuilder strBuilder74 = strBuilder24.append(stringBuffer66);
        org.apache.commons.lang3.text.StrBuilder strBuilder77 = strBuilder1.appendFixedWidthPadRight((java.lang.Object) stringBuffer66, 100129473, 'g');
        org.apache.commons.lang3.text.StrBuilder strBuilder78 = strBuilder1.reverse();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(strBuilder5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strBuilder13);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(strBuilder19);
        org.junit.Assert.assertNotNull(strBuilder22);
        org.junit.Assert.assertNotNull(strBuilder24);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + (-1) + "'", int28 == (-1));
        org.junit.Assert.assertNotNull(strBuilder30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(strBuilder35);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(strBuilder40);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNotNull(strBuilder46);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(strBuilder51);
        org.junit.Assert.assertNotNull(strBuilder54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "hi!" + "'", str55, "hi!");
        org.junit.Assert.assertNotNull(strBuilder58);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "" + "'", str63, "");
        org.junit.Assert.assertNotNull(stringBuffer66);
        org.junit.Assert.assertEquals(stringBuffer66.toString(), "");
        org.junit.Assert.assertNotNull(strBuilder67);
        org.junit.Assert.assertNotNull(strBuilder70);
        org.junit.Assert.assertNotNull(strBuilder73);
        org.junit.Assert.assertNotNull(strBuilder74);
        org.junit.Assert.assertNotNull(strBuilder77);
        org.junit.Assert.assertNotNull(strBuilder78);
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1075");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1076");
        java.lang.Object[] objArray2 = new java.lang.Object[] { "", (-1.0d) };
        int int3 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[, -1.0]");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1074789439) + "'", int3 == (-1074789439));
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1077");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer[] stringBufferArray1 = new java.lang.StringBuffer[] { stringBuffer0 };
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuffer stringBuffer2 = org.apache.commons.lang3.ObjectUtils.median(stringBufferArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The validated array contains null element at index: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBufferArray1);
        org.junit.Assert.assertArrayEquals(stringBufferArray1, new java.lang.StringBuffer[] { null });
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1078");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) true);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4cf" + "'", str1, "4cf");
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1079");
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
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1080");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (short) -1, (java.lang.Object) 0L);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1081");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.Class<java.lang.StringBuilder> stringBuilderClass1 = org.apache.commons.lang3.ObjectUtils.getClass(stringBuilder0);
        org.junit.Assert.assertNull(stringBuilderClass1);
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1082");
        java.lang.Appendable appendable0 = null;
        java.lang.Class<java.lang.Appendable> appendableClass1 = org.apache.commons.lang3.ObjectUtils.getClass(appendable0);
        org.junit.Assert.assertNull(appendableClass1);
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1083");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) ' ', "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1084");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (byte) -1);
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1085");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0L, (java.lang.Object) false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1086");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer[] stringBufferArray1 = new java.lang.StringBuffer[] { stringBuffer0 };
        java.lang.StringBuffer stringBuffer2 = org.apache.commons.lang3.ObjectUtils.min(stringBufferArray1);
        org.junit.Assert.assertNotNull(stringBufferArray1);
        org.junit.Assert.assertArrayEquals(stringBufferArray1, new java.lang.StringBuffer[] { null });
        org.junit.Assert.assertNull(stringBuffer2);
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1087");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1088");
        java.lang.Appendable appendable0 = null;
        java.lang.Appendable[] appendableArray1 = new java.lang.Appendable[] { appendable0 };
        java.lang.Appendable appendable2 = org.apache.commons.lang3.ObjectUtils.firstNonNull(appendableArray1);
        org.junit.Assert.assertNotNull(appendableArray1);
        org.junit.Assert.assertArrayEquals(appendableArray1, new java.lang.Appendable[] { null });
        org.junit.Assert.assertNull(appendable2);
    }

    @Test
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1089");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 1.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1090");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (byte) -1 };
        int int2 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[-1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[-1]");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 30 + "'", int2 == 30);
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1091");
        java.io.Closeable closeable0 = null;
        java.io.Closeable closeable1 = org.apache.commons.lang3.ObjectUtils.clone(closeable0);
        org.junit.Assert.assertNull(closeable1);
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1092");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) '4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1093");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) '#');
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1094");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 1, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1095");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (byte) -1);
// flaky "14) test1095(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1675be37" + "'", str1, "1675be37");
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1096");
        java.util.Iterator<java.lang.String> strItor0 = null;
        java.util.Iterator<java.lang.String> strItor1 = null;
        java.util.Iterator<java.lang.String> strItor2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(strItor0, strItor1);
        org.junit.Assert.assertNull(strItor2);
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1097");
        java.lang.StringBuilder[] stringBuilderArray0 = new java.lang.StringBuilder[] {};
        java.lang.StringBuilder stringBuilder1 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray0);
        org.junit.Assert.assertNotNull(stringBuilderArray0);
        org.junit.Assert.assertArrayEquals(stringBuilderArray0, new java.lang.StringBuilder[] {});
        org.junit.Assert.assertNull(stringBuilder1);
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1098");
        java.lang.Object obj1 = null;
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10.0f, obj1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1099");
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
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1100");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (short) 1, 0L };
        int int3 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[1, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[1, 0]");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 992 + "'", int3 == 992);
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1101");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 0);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 0.0d + "'", double1 == 0.0d);
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1102");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 10);
// flaky "15) test1102(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "39eef96a" + "'", str1, "39eef96a");
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1103");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1104");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuilder stringBuilder2 = org.apache.commons.lang3.ObjectUtils.median(stringBuilderArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The validated array contains null element at index: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1105");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) (short) 10);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 10 + "'", short1 == (short) 10);
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1106");
        java.lang.AutoCloseable autoCloseable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.AutoCloseable autoCloseable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(autoCloseable0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1107");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) "hi!", duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1108");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1109");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (byte) 100);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 100.0f + "'", float1 == 100.0f);
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1110");
        java.lang.Object[] objArray4 = new java.lang.Object[] { (short) 10, 1L, 10.0f, (-1L) };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[10, 1, 10.0, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[10, 1, 10.0, -1]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1111");
        java.util.function.Supplier<java.io.Closeable> closeableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Closeable>[] closeableSupplierArray3 = (java.util.function.Supplier<java.io.Closeable>[]) supplierArray2;
        closeableSupplierArray3[0] = closeableSupplier0;
        java.io.Closeable closeable6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(closeableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(closeableSupplierArray3);
        org.junit.Assert.assertArrayEquals(closeableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(closeable6);
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1112");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1113");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (byte) 100);
    }

    @Test
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1114");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 10.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1115");
        java.io.Closeable closeable0 = null;
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] { closeable0 };
        java.io.Closeable[] closeableArray2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(closeableArray1);
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertArrayEquals(closeableArray2, new java.io.Closeable[] { null });
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1116");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (-1L));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1117");
        char[] charArray3 = new char[] { '#', 'a', 'a' };
        char[] charArray5 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(charArray3, "");
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { '#', 'a', 'a' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', 'a', 'a' });
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1118");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) 100.0d);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "40590000" + "'", str1, "40590000");
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1119");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1120");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 1.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1121");
        java.lang.Object[] objArray5 = new java.lang.Object[] { 0, 100.0f, (short) 10, false, ' ' };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[0, 100.0, 10, false,  ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[0, 100.0, 10, false,  ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1122");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1123");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 0.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1124");
        java.util.Iterator<java.lang.String> strItor0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.Iterator<java.lang.String> strItor2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strItor0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: hi!");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1125");
        java.lang.Object obj1 = org.apache.commons.lang3.ObjectUtils.CONST((java.lang.Object) (byte) 100);
        org.junit.Assert.assertEquals("'" + obj1 + "' != '" + (byte) 100 + "'", obj1, (byte) 100);
    }

    @Test
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1126");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (short) 1, (java.lang.Object) 100.0f);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1127");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 1.0d, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0" + "'", str2, "1.0");
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1128");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[] supplierArraySupplierArray2 = (java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[]) supplierArray1;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(serializableSupplierArray3);
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1129");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 0.0d, (-1), 0.0d };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0.0, -1, 0.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0.0, -1, 0.0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1130");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = null;
        org.apache.commons.lang3.text.StrBuilder strBuilder2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(strBuilder0, strBuilder1);
        org.junit.Assert.assertNull(strBuilder2);
    }

    @Test
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1131");
        java.lang.reflect.AnnotatedElement annotatedElement0 = null;
        java.lang.Class<java.lang.reflect.AnnotatedElement> annotatedElementClass1 = org.apache.commons.lang3.ObjectUtils.getClass(annotatedElement0);
        org.junit.Assert.assertNull(annotatedElementClass1);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1132");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 100.0f, 0.0d, 1.0d, (short) 100 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[100.0, 0.0, 1.0, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[100.0, 0.0, 1.0, 100]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1133");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Closeable[]>[] closeableArraySupplierArray2 = (java.util.function.Supplier<java.io.Closeable[]>[]) supplierArray1;
        java.io.Closeable[] closeableArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<java.io.Closeable[]>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(closeableArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(closeableArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(closeableArray3);
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1134");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        java.lang.StringBuilder stringBuilder2 = org.apache.commons.lang3.ObjectUtils.max(stringBuilderArray1);
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
        org.junit.Assert.assertNull(stringBuilder2);
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1135");
        java.util.ListIterator<java.lang.String> strItor0 = null;
        java.util.ListIterator<java.lang.String> strItor1 = org.apache.commons.lang3.ObjectUtils.CONST(strItor0);
        org.junit.Assert.assertNull(strItor1);
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1136");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 10.0d);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10.0" + "'", str1, "10.0");
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1137");
        java.io.Closeable closeable0 = null;
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] { closeable0 };
        java.io.Closeable closeable2 = null;
        java.io.Closeable[] closeableArray3 = new java.io.Closeable[] { closeable2 };
        java.io.Closeable closeable4 = null;
        java.io.Closeable[] closeableArray5 = new java.io.Closeable[] { closeable4 };
        java.io.Closeable closeable6 = null;
        java.io.Closeable[] closeableArray7 = new java.io.Closeable[] { closeable6 };
        java.io.Closeable closeable8 = null;
        java.io.Closeable[] closeableArray9 = new java.io.Closeable[] { closeable8 };
        java.io.Closeable closeable10 = null;
        java.io.Closeable[] closeableArray11 = new java.io.Closeable[] { closeable10 };
        java.io.Closeable[][] closeableArray12 = new java.io.Closeable[][] { closeableArray1, closeableArray3, closeableArray5, closeableArray7, closeableArray9, closeableArray11 };
        java.io.Closeable[] closeableArray13 = org.apache.commons.lang3.ObjectUtils.firstNonNull(closeableArray12);
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray3);
        org.junit.Assert.assertArrayEquals(closeableArray3, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray5);
        org.junit.Assert.assertArrayEquals(closeableArray5, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray7);
        org.junit.Assert.assertArrayEquals(closeableArray7, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray9);
        org.junit.Assert.assertArrayEquals(closeableArray9, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray11);
        org.junit.Assert.assertArrayEquals(closeableArray11, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray12);
        org.junit.Assert.assertNotNull(closeableArray13);
        org.junit.Assert.assertArrayEquals(closeableArray13, new java.io.Closeable[] { null });
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1138");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (short) 0);
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1139");
        java.io.Closeable closeable0 = null;
        java.io.Closeable closeable1 = null;
        java.io.Closeable closeable2 = org.apache.commons.lang3.ObjectUtils.getIfNull(closeable0, closeable1);
        org.junit.Assert.assertNull(closeable2);
    }

    @Test
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1140");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (short) 0, (java.lang.Object) (-1L));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1141");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 1.0f, 100.0f };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[1.0, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[1.0, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1142");
        java.lang.constant.Constable constable1 = org.apache.commons.lang3.ObjectUtils.CONST((java.lang.constant.Constable) (byte) 100);
        org.junit.Assert.assertEquals("'" + constable1 + "' != '" + (byte) 100 + "'", constable1, (byte) 100);
    }

    @Test
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1143");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1144");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) '4');
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1145");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.text.StrTokenizer strTokenizer2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strTokenizer0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1146");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 100L, "", 0.0d, 1L };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[100, , 0.0, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[100, , 0.0, 1]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1147");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 100.0f);
// flaky "16) test1147(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6af554ef" + "'", str1, "6af554ef");
    }

    @Test
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1148");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 'a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1149");
        java.io.Closeable closeable0 = null;
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] { closeable0 };
        java.io.Closeable[] closeableArray2 = org.apache.commons.lang3.ObjectUtils.clone(closeableArray1);
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] { null });
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertArrayEquals(closeableArray2, new java.io.Closeable[] { null });
    }

    @Test
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1150");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1151");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField1 = org.apache.commons.lang3.ObjectUtils.CONST(wildcardClassOfField0);
        org.junit.Assert.assertNull(wildcardClassOfField1);
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1152");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST((byte) 10);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 10 + "'", byte1 == (byte) 10);
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1153");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1154");
        java.io.Closeable[] closeableArray0 = new java.io.Closeable[] {};
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(closeableArray0, strSupplier1);
        org.junit.Assert.assertNotNull(closeableArray0);
        org.junit.Assert.assertArrayEquals(closeableArray0, new java.io.Closeable[] {});
    }

    @Test
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1155");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1156");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1157");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (-1));
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + (-1.0d) + "'", double1 == (-1.0d));
    }

    @Test
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1158");
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray0 = new org.apache.commons.lang3.ObjectUtils[] {};
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(objectUtilsArray0);
        org.junit.Assert.assertNotNull(objectUtilsArray0);
        org.junit.Assert.assertArrayEquals(objectUtilsArray0, new org.apache.commons.lang3.ObjectUtils[] {});
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] {});
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1159");
        java.lang.Object[] objArray5 = new java.lang.Object[] { "", 0.0f, 100, 10.0f, "" };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[, 0.0, 100, 10.0, ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[, 0.0, 100, 10.0, ]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1160");
        java.lang.StringBuilder stringBuilder0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(stringBuilder0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1161");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (-1L) };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[-1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[-1]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1162");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (short) 100);
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1163");
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.io.Serializable) 0L, strSupplier1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1164");
        java.lang.Object[] objArray3 = new java.lang.Object[] { ' ', 100, '#' };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[ , 100, #]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[ , 100, #]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1165");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (short) 1, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1166");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) "hi!", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1167");
        int int3 = org.apache.commons.lang3.ObjectUtils.compare("", "", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1168");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.StringBuilder[]>[] stringBuilderArraySupplierArray2 = (java.util.function.Supplier<java.lang.StringBuilder[]>[]) supplierArray1;
        java.lang.StringBuilder[] stringBuilderArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(stringBuilderArraySupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(stringBuilderArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(stringBuilderArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(stringBuilderArray3);
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1169");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1170");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1171");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 100, (java.lang.Object) 1.0d);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1172");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        java.lang.StringBuilder stringBuilder2 = org.apache.commons.lang3.ObjectUtils.min(stringBuilderArray1);
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
        org.junit.Assert.assertNull(stringBuilder2);
    }

    @Test
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1173");
        java.lang.Object obj0 = null;
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex(obj0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1174");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        // The following exception was thrown during execution in test generation
        try {
            java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray4 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(serializableSupplierArray2, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: hi!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1175");
        java.io.Flushable flushable0 = null;
        java.lang.Class<java.io.Flushable> flushableClass1 = org.apache.commons.lang3.ObjectUtils.getClass(flushable0);
        org.junit.Assert.assertNull(flushableClass1);
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1176");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (byte) 0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1177");
        java.lang.reflect.AnnotatedElement annotatedElement0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(annotatedElement0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1178");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 'a', (-1.0f) };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[a, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[a, -1.0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1179");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) false);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1180");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 100.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1181");
        java.io.Closeable closeable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.io.Closeable closeable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(closeable0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1182");
        java.io.Flushable flushable0 = null;
        java.io.Flushable[] flushableArray1 = new java.io.Flushable[] { flushable0 };
        java.io.Flushable flushable2 = org.apache.commons.lang3.ObjectUtils.firstNonNull(flushableArray1);
        org.junit.Assert.assertNotNull(flushableArray1);
        org.junit.Assert.assertArrayEquals(flushableArray1, new java.io.Flushable[] { null });
        org.junit.Assert.assertNull(flushable2);
    }

    @Test
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1183");
        java.io.Serializable serializable2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.io.Serializable) 100.0f, "hi!");
        org.junit.Assert.assertEquals("'" + serializable2 + "' != '" + 100.0f + "'", serializable2, 100.0f);
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1184");
        int int2 = org.apache.commons.lang3.ObjectUtils.compare("", "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-3) + "'", int2 == (-3));
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1185");
        int int2 = org.apache.commons.lang3.ObjectUtils.compare("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1186");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 100.0d };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[100.0]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1187");
        java.lang.Object[] objArray4 = new java.lang.Object[] { (byte) 10, (short) 10, ' ', 0 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[10, 10,  , 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[10, 10,  , 0]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1188");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) '4');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "34" + "'", str1, "34");
    }

    @Test
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1189");
        char char1 = org.apache.commons.lang3.ObjectUtils.CONST('#');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '#' + "'", char1 == '#');
    }

    @Test
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1190");
        java.io.Flushable flushable0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(flushable0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1191");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) '#');
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 35.0d + "'", double1 == 35.0d);
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1192");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1193");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        java.lang.StringBuilder stringBuilder2 = org.apache.commons.lang3.ObjectUtils.firstNonNull(stringBuilderArray1);
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
        org.junit.Assert.assertNull(stringBuilder2);
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1194");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.reflect.Type>[] typeSupplierArray2 = (java.util.function.Supplier<java.lang.reflect.Type>[]) supplierArray1;
        java.lang.reflect.Type type3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull((java.util.function.Supplier<java.lang.reflect.Type>[]) supplierArray1);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(typeSupplierArray2);
        org.junit.Assert.assertArrayEquals(typeSupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(type3);
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1195");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1196");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder stringBuilder1 = null;
        int int2 = org.apache.commons.lang3.ObjectUtils.compare(stringBuilder0, stringBuilder1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1197");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1198");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder stringBuilder1 = null;
        int int3 = org.apache.commons.lang3.ObjectUtils.compare(stringBuilder0, stringBuilder1, false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1199");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (-1.0f));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1200");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (short) -1);
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1201");
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray0 = new org.apache.commons.lang3.ObjectUtils[] {};
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = org.apache.commons.lang3.ObjectUtils.clone(objectUtilsArray0);
        org.junit.Assert.assertNotNull(objectUtilsArray0);
        org.junit.Assert.assertArrayEquals(objectUtilsArray0, new org.apache.commons.lang3.ObjectUtils[] {});
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] {});
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1202");
        java.lang.Object obj1 = null;
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 'a', obj1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1203");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (byte) 100, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1204");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration genericDeclaration1 = org.apache.commons.lang3.ObjectUtils.CONST(genericDeclaration0);
        org.junit.Assert.assertNull(genericDeclaration1);
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1205");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 100L };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[100]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1206");
        java.lang.Object[] objArray0 = new java.lang.Object[] {};
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray0);
        org.junit.Assert.assertNotNull(objArray0);
        org.junit.Assert.assertArrayEquals(objArray0, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1207");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(strBuilder0);
        org.junit.Assert.assertNull(strBuilder1);
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1208");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "hi!", "hi!", "hi!" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.mode(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "hi!", "hi!", "hi!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1209");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (byte) -1);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) -1 + "'", byte1 == (byte) -1);
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1210");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 1L);
// flaky "17) test1210(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "28058dd0" + "'", str1, "28058dd0");
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1211");
        char[] charArray3 = new char[] { 'a', ' ', '4' };
        char[] charArray5 = new char[] { ' ' };
        char[] charArray6 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(charArray3, charArray5);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { 'a', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ' });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'a', ' ', '4' });
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1212");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) '#');
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1213");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (short) 0, 100.0f };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0, 100.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0, 100.0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1214");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (byte) 100, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100" + "'", str2, "100");
    }

    @Test
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1215");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils0 };
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtilsArray1);
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray2);
        org.junit.Assert.assertArrayEquals(objectUtilsArray2, new org.apache.commons.lang3.ObjectUtils[] { null });
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1216");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[] supplierArraySupplierArray2 = (java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[]) supplierArray1;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(supplierArraySupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(supplierArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(serializableSupplierArray3);
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1217");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer stringBuffer1 = null;
        int int3 = org.apache.commons.lang3.ObjectUtils.compare(stringBuffer0, stringBuffer1, true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1218");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (byte) 1, 10L };
        java.util.function.Supplier<java.lang.String> strSupplier3 = null;
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.toString(objArray2, strSupplier3);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[1, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[1, 10]");
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1219");
        java.lang.Cloneable cloneable0 = null;
        java.lang.Cloneable cloneable1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(cloneable0);
        org.junit.Assert.assertNull(cloneable1);
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1220");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1221");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(objectUtils0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1222");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (-1L), (byte) 1 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[-1, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[-1, 1]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1223");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1224");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (short) 100, (java.lang.Object) (-1.0d));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1225");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer0 = null;
        org.apache.commons.lang3.text.StrTokenizer strTokenizer1 = org.apache.commons.lang3.ObjectUtils.clone(strTokenizer0);
        org.junit.Assert.assertNull(strTokenizer1);
    }

    @Test
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1226");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1227");
        java.lang.StringBuffer stringBuffer0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(stringBuffer0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1228");
        java.util.stream.IntStream intStream0 = null;
        java.util.stream.IntStream[] intStreamArray1 = new java.util.stream.IntStream[] { intStream0 };
        java.util.stream.IntStream intStream2 = org.apache.commons.lang3.ObjectUtils.mode(intStreamArray1);
        org.junit.Assert.assertNotNull(intStreamArray1);
        org.junit.Assert.assertArrayEquals(intStreamArray1, new java.util.stream.IntStream[] { null });
        org.junit.Assert.assertNull(intStream2);
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1229");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(intBaseStream0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1230");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.lang.StringBuilder[]>[] stringBuilderArraySupplierArray2 = (java.util.function.Supplier<java.lang.StringBuilder[]>[]) supplierArray1;
        java.lang.StringBuilder[] stringBuilderArray3 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(stringBuilderArraySupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(stringBuilderArraySupplierArray2);
        org.junit.Assert.assertArrayEquals(stringBuilderArraySupplierArray2, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNull(stringBuilderArray3);
    }

    @Test
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1231");
        java.lang.String[] strArray5 = new java.lang.String[] { "hi!", "", "", "", "" };
        java.lang.String str6 = org.apache.commons.lang3.ObjectUtils.median(strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!", "", "", "", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1232");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) ' ');
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 32.0f + "'", float1 == 32.0f);
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1233");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) (byte) 10);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 10 + "'", short1 == (short) 10);
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1234");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) ' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1235");
        java.lang.Object[] objArray4 = new java.lang.Object[] { '4', false, '4', (byte) 1 };
        int int5 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[4, false, 4, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[4, false, 4, 1]");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 3663023 + "'", int5 == 3663023);
    }

    @Test
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1236");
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
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1237");
        java.lang.Object[] objArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.allNull(objArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1238");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 100L, 100L, 0, 1.0f };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[100, 100, 0, 1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[100, 100, 0, 1.0]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1239");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1240");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (byte) -1, (java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1241");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1242");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (short) 0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1243");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((-1));
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) -1 + "'", byte1 == (byte) -1);
    }

    @Test
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1244");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) ' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1245");
        java.lang.Class<?> wildcardClass0 = null;
        java.lang.Class[] classArray2 = new java.lang.Class[1];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray3 = (java.lang.Class<?>[]) classArray2;
        wildcardClassArray3[0] = wildcardClass0;
        java.lang.Class<?> wildcardClass6 = org.apache.commons.lang3.ObjectUtils.mode(wildcardClassArray3);
        org.junit.Assert.assertNotNull(classArray2);
        org.junit.Assert.assertArrayEquals(classArray2, new java.lang.Class[] { null });
        org.junit.Assert.assertNotNull(wildcardClassArray3);
        org.junit.Assert.assertArrayEquals(wildcardClassArray3, new java.lang.Class[] { null });
        org.junit.Assert.assertNull(wildcardClass6);
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1246");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (short) 10, (byte) 10, "" };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10, 10, ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10, 10, ]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1247");
        java.lang.Cloneable[] cloneableArray0 = new java.lang.Cloneable[] {};
        java.lang.Cloneable cloneable1 = org.apache.commons.lang3.ObjectUtils.mode(cloneableArray0);
        org.junit.Assert.assertNotNull(cloneableArray0);
        org.junit.Assert.assertArrayEquals(cloneableArray0, new java.lang.Cloneable[] {});
        org.junit.Assert.assertNull(cloneable1);
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1248");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1249");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 0.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1250");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 1L };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[1]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1251");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        java.lang.Object obj1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, obj1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1252");
        java.lang.invoke.TypeDescriptor typeDescriptor0 = null;
        java.lang.invoke.TypeDescriptor typeDescriptor1 = null;
        java.lang.invoke.TypeDescriptor typeDescriptor2 = org.apache.commons.lang3.ObjectUtils.getIfNull(typeDescriptor0, typeDescriptor1);
        org.junit.Assert.assertNull(typeDescriptor2);
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1253");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.lang.CharSequence) "", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: ");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1254");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray0 = new java.lang.reflect.GenericDeclaration[] {};
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(genericDeclarationArray0, strSupplier1);
        org.junit.Assert.assertNotNull(genericDeclarationArray0);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray0, new java.lang.reflect.GenericDeclaration[] {});
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1255");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 10.0d + "'", double1 == 10.0d);
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1256");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1257");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1258");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1259");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (byte) 1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1" + "'", str1, "1");
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1260");
        java.util.function.Supplier[][][] supplierArray1 = new java.util.function.Supplier[0][][];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[][][] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[][][]) supplierArray1;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray3 = org.apache.commons.lang3.ObjectUtils.mode(serializableSupplierArray2);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[][][] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[][][] {});
        org.junit.Assert.assertNull(serializableSupplierArray3);
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1261");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (byte) 0, '4', (byte) 10 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0, 4, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0, 4, 10]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1262");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        java.lang.Class<org.apache.commons.lang3.builder.Builder<java.lang.String>> strBuilderClass1 = org.apache.commons.lang3.ObjectUtils.getClass(strBuilder0);
        org.junit.Assert.assertNull(strBuilderClass1);
    }

    @Test
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1263");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) 0L);
// flaky "18) test1263(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "688f236c" + "'", str1, "688f236c");
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1264");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1265");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray1 = new java.lang.reflect.GenericDeclaration[] { genericDeclaration0 };
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray2 = new java.lang.reflect.GenericDeclaration[] {};
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray3 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(genericDeclarationArray1, genericDeclarationArray2);
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[] { null });
        org.junit.Assert.assertNotNull(genericDeclarationArray2);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray2, new java.lang.reflect.GenericDeclaration[] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray3);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray3, new java.lang.reflect.GenericDeclaration[] { null });
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1266");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0.0d, (java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1267");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (short) 100);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 100.0f + "'", float1 == 100.0f);
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1268");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 0L, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1269");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream1 = null;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream2 = org.apache.commons.lang3.ObjectUtils.getIfNull(intBaseStream0, intBaseStream1);
        org.junit.Assert.assertNull(intBaseStream2);
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1270");
        char[][] charArray0 = new char[][] {};
        char[][] charArray1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(charArray0);
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[][] {});
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[][] {});
    }

    @Test
    public void test1271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1271");
        java.lang.Object[] objArray1 = new java.lang.Object[] { true };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[true]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[true]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1272");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 100.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1273");
        java.util.function.Supplier<java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>> intBaseStreamSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>>[] intBaseStreamSupplierArray3 = (java.util.function.Supplier<java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>>[]) supplierArray2;
        intBaseStreamSupplierArray3[0] = intBaseStreamSupplier0;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(intBaseStreamSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(intBaseStreamSupplierArray3);
        org.junit.Assert.assertArrayEquals(intBaseStreamSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(intBaseStream6);
    }

    @Test
    public void test1274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1274");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT(0);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 0 + "'", short1 == (short) 0);
    }

    @Test
    public void test1275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1275");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (-1.0f), (short) 10 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[-1.0, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[-1.0, 10]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1276");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 10.0f, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10.0" + "'", str2, "10.0");
    }

    @Test
    public void test1277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1277");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1278");
        java.lang.Object[][] objArray0 = new java.lang.Object[][] {};
        java.lang.Object[] objArray1 = org.apache.commons.lang3.ObjectUtils.mode(objArray0);
        org.junit.Assert.assertNotNull(objArray0);
        org.junit.Assert.assertArrayEquals(objArray0, new java.lang.Object[][] {});
        org.junit.Assert.assertNull(objArray1);
    }

    @Test
    public void test1279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1279");
        java.lang.StringBuilder[] stringBuilderArray0 = new java.lang.StringBuilder[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuilder[] stringBuilderArray1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(stringBuilderArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: object");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuilderArray0);
        org.junit.Assert.assertArrayEquals(stringBuilderArray0, new java.lang.StringBuilder[] {});
    }

    @Test
    public void test1280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1280");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer[] stringBufferArray1 = new java.lang.StringBuffer[] { stringBuffer0 };
        java.lang.StringBuffer stringBuffer2 = org.apache.commons.lang3.ObjectUtils.mode(stringBufferArray1);
        org.junit.Assert.assertNotNull(stringBufferArray1);
        org.junit.Assert.assertArrayEquals(stringBufferArray1, new java.lang.StringBuffer[] { null });
        org.junit.Assert.assertNull(stringBuffer2);
    }

    @Test
    public void test1281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1281");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 1L, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1" + "'", str2, "1");
    }

    @Test
    public void test1282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1282");
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.CharSequence) "", strSupplier1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1283");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 1L, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1" + "'", str2, "1");
    }

    @Test
    public void test1284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1284");
        char[] charArray3 = new char[] { '4', '#', 'a' };
        char[] charArray7 = new char[] { '4', '#', 'a' };
        char[][] charArray8 = new char[][] { charArray3, charArray7 };
        char[] charArray15 = new char[] { ' ', '4', '#', '#', 'a', ' ' };
        char[][] charArray16 = new char[][] { charArray15 };
        char[][] charArray17 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(charArray8, charArray16);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { ' ', '4', '#', '#', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertNotNull(charArray17);
    }

    @Test
    public void test1285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1285");
        java.lang.reflect.AnnotatedElement annotatedElement0 = null;
        java.lang.reflect.AnnotatedElement annotatedElement1 = org.apache.commons.lang3.ObjectUtils.clone(annotatedElement0);
        org.junit.Assert.assertNull(annotatedElement1);
    }

    @Test
    public void test1286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1286");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder[] stringBuilderArray1 = new java.lang.StringBuilder[] { stringBuilder0 };
        java.lang.StringBuilder[] stringBuilderArray2 = org.apache.commons.lang3.ObjectUtils.CONST(stringBuilderArray1);
        org.junit.Assert.assertNotNull(stringBuilderArray1);
        org.junit.Assert.assertArrayEquals(stringBuilderArray1, new java.lang.StringBuilder[] { null });
        org.junit.Assert.assertNotNull(stringBuilderArray2);
        org.junit.Assert.assertArrayEquals(stringBuilderArray2, new java.lang.StringBuilder[] { null });
    }

    @Test
    public void test1287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1287");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE(10);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 10 + "'", byte1 == (byte) 10);
    }

    @Test
    public void test1288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1288");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer0 = null;
        org.apache.commons.lang3.text.StrTokenizer strTokenizer1 = org.apache.commons.lang3.ObjectUtils.CONST(strTokenizer0);
        org.junit.Assert.assertNull(strTokenizer1);
    }

    @Test
    public void test1289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1289");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) '#', (java.lang.Object) true);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1290");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 0L };
        int int2 = org.apache.commons.lang3.ObjectUtils.hashCodeMulti(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[0]");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 31 + "'", int2 == 31);
    }

    @Test
    public void test1291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1291");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (short) -1, (java.lang.Object) 10.0d);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1292");
        java.io.Writer writer0 = null;
        java.io.Writer writer1 = null;
        java.io.Writer writer2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(writer0, writer1);
        org.junit.Assert.assertNull(writer2);
    }

    @Test
    public void test1293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1293");
        int int3 = org.apache.commons.lang3.ObjectUtils.compare("hi!", "", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test1294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1294");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) false, (java.lang.Object) 1.0f);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1295");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 1L);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1296");
        java.lang.String[] strArray0 = new java.lang.String[] {};
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.max(strArray0);
        org.junit.Assert.assertNotNull(strArray0);
        org.junit.Assert.assertArrayEquals(strArray0, new java.lang.String[] {});
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test1297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1297");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 10.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1298");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 100L, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100" + "'", str2, "100");
    }

    @Test
    public void test1299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1299");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((int) (byte) 0);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 0 + "'", short1 == (short) 0);
    }

    @Test
    public void test1300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1300");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        java.lang.Class<org.apache.commons.lang3.text.StrBuilder> strBuilderClass1 = org.apache.commons.lang3.ObjectUtils.getClass(strBuilder0);
        org.junit.Assert.assertNull(strBuilderClass1);
    }

    @Test
    public void test1301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1301");
        java.lang.Object obj0 = null;
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty(obj0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1302");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 10, "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10" + "'", str2, "10");
    }

    @Test
    public void test1303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1303");
        java.lang.invoke.TypeDescriptor typeDescriptor0 = null;
        java.lang.Class<java.lang.invoke.TypeDescriptor> typeDescriptorClass1 = org.apache.commons.lang3.ObjectUtils.getClass(typeDescriptor0);
        org.junit.Assert.assertNull(typeDescriptorClass1);
    }

    @Test
    public void test1304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1304");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (byte) 1);
    }

    @Test
    public void test1305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1305");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (byte) 10, 10 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[10, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[10, 10]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1306");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) '#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1307");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer stringBuffer1 = null;
        int int2 = org.apache.commons.lang3.ObjectUtils.compare(stringBuffer0, stringBuffer1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1308");
        java.util.Iterator<java.lang.String> strItor0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.Iterator<java.lang.String> strItor1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(strItor0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1309");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 1);
    }

    @Test
    public void test1310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1310");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer stringBuffer1 = null;
        int int3 = org.apache.commons.lang3.ObjectUtils.compare(stringBuffer0, stringBuffer1, false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1311");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (-1), (java.lang.Object) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1312");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 0, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1313");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) (-1.0f));
    }

    @Test
    public void test1314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1314");
        java.lang.Readable readable0 = null;
        java.lang.Readable readable1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(readable0);
        org.junit.Assert.assertNull(readable1);
    }

    @Test
    public void test1315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1315");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1316");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1317");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 0.0f, '#', 1.0d, (short) 1, 100.0d, '4' };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[0.0, #, 1.0, 1, 100.0, 4]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[0.0, #, 1.0, 1, 100.0, 4]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1318");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 100.0d);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1319");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0.0f, (java.lang.Object) 10);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1320");
        java.lang.StringBuffer[] stringBufferArray0 = new java.lang.StringBuffer[] {};
        java.lang.StringBuffer stringBuffer1 = org.apache.commons.lang3.ObjectUtils.min(stringBufferArray0);
        org.junit.Assert.assertNotNull(stringBufferArray0);
        org.junit.Assert.assertArrayEquals(stringBufferArray0, new java.lang.StringBuffer[] {});
        org.junit.Assert.assertNull(stringBuffer1);
    }

    @Test
    public void test1321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1321");
        java.io.Writer[] writerArray0 = new java.io.Writer[] {};
        java.io.Writer writer1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(writerArray0);
        org.junit.Assert.assertNotNull(writerArray0);
        org.junit.Assert.assertArrayEquals(writerArray0, new java.io.Writer[] {});
        org.junit.Assert.assertNull(writer1);
    }

    @Test
    public void test1322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1322");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1323");
        java.lang.String[] strArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.median(strArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The validated array is empty");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1324");
        java.lang.StringBuffer[] stringBufferArray0 = null;
        java.lang.StringBuffer stringBuffer1 = org.apache.commons.lang3.ObjectUtils.max(stringBufferArray0);
        org.junit.Assert.assertNull(stringBuffer1);
    }

    @Test
    public void test1325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1325");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.hashCodeHex((java.lang.Object) (-1.0d));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "bff00000" + "'", str1, "bff00000");
    }

    @Test
    public void test1326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1326");
        java.lang.Object[] objArray4 = new java.lang.Object[] { 'a', 100.0f, "hi!", 10.0d };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[a, 100.0, hi!, 10.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[a, 100.0, hi!, 10.0]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1327");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 0.0d, (byte) -1 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0.0, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0.0, -1]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1328");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 100 + "'", int1 == 100);
    }

    @Test
    public void test1329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1329");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField1 = org.apache.commons.lang3.ObjectUtils.clone(wildcardClassOfField0);
        org.junit.Assert.assertNull(wildcardClassOfField1);
    }

    @Test
    public void test1330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1330");
        java.util.function.Supplier<java.io.Serializable> serializableSupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray3 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray2;
        serializableSupplierArray3[0] = serializableSupplier0;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray6 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(serializableSupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray3);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(serializableSupplierArray6);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray6, new java.util.function.Supplier[] { null });
    }

    @Test
    public void test1331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1331");
        java.io.Flushable flushable0 = null;
        java.io.Flushable flushable1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(flushable0);
        org.junit.Assert.assertNull(flushable1);
    }

    @Test
    public void test1332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1332");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) '#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test1333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1333");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) "hi!");
    }

    @Test
    public void test1334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1334");
        java.io.Closeable closeable0 = null;
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] { closeable0 };
        java.util.function.Supplier<java.lang.String> strSupplier2 = null;
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.toString(closeableArray1, strSupplier2);
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] { null });
    }

    @Test
    public void test1335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1335");
        java.util.ListIterator<java.lang.String> strItor0 = null;
        java.util.ListIterator<java.lang.String> strItor1 = null;
        java.util.ListIterator<java.lang.String> strItor2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(strItor0, strItor1);
        org.junit.Assert.assertNull(strItor2);
    }

    @Test
    public void test1336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1336");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (short) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10" + "'", str1, "10");
    }

    @Test
    public void test1337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1337");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) (byte) 10);
// flaky "19) test1337(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3498ace8" + "'", str1, "3498ace8");
    }

    @Test
    public void test1338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1338");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1339");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1340");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils0 };
        org.apache.commons.lang3.ObjectUtils objectUtils2 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray3 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils2 };
        org.apache.commons.lang3.ObjectUtils objectUtils4 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray5 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils4 };
        org.apache.commons.lang3.ObjectUtils objectUtils6 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray7 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils6 };
        org.apache.commons.lang3.ObjectUtils[][] objectUtilsArray8 = new org.apache.commons.lang3.ObjectUtils[][] { objectUtilsArray1, objectUtilsArray3, objectUtilsArray5, objectUtilsArray7 };
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray9 = org.apache.commons.lang3.ObjectUtils.firstNonNull(objectUtilsArray8);
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray3);
        org.junit.Assert.assertArrayEquals(objectUtilsArray3, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray5);
        org.junit.Assert.assertArrayEquals(objectUtilsArray5, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray7);
        org.junit.Assert.assertArrayEquals(objectUtilsArray7, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray8);
        org.junit.Assert.assertNotNull(objectUtilsArray9);
        org.junit.Assert.assertArrayEquals(objectUtilsArray9, new org.apache.commons.lang3.ObjectUtils[] { null });
    }

    @Test
    public void test1341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1341");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1342");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test1343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1343");
        java.lang.String[] strArray3 = new java.lang.String[] { "hi!", "hi!", "" };
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.max(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "hi!", "hi!", "" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test1344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1344");
        java.util.stream.BaseStream[] baseStreamArray1 = new java.util.stream.BaseStream[0];
        @SuppressWarnings("unchecked")
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[] intBaseStreamArray2 = (java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>[]) baseStreamArray1;
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream3 = org.apache.commons.lang3.ObjectUtils.firstNonNull(intBaseStreamArray2);
        org.junit.Assert.assertNotNull(baseStreamArray1);
        org.junit.Assert.assertArrayEquals(baseStreamArray1, new java.util.stream.BaseStream[] {});
        org.junit.Assert.assertNotNull(intBaseStreamArray2);
        org.junit.Assert.assertArrayEquals(intBaseStreamArray2, new java.util.stream.BaseStream[] {});
        org.junit.Assert.assertNull(intBaseStream3);
    }

    @Test
    public void test1345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1345");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1346");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 'a', (-1.0d), (byte) 0 };
        java.lang.Object[] objArray4 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[a, -1.0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[a, -1.0, 0]");
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[a, -1.0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[a, -1.0, 0]");
    }

    @Test
    public void test1347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1347");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (short) 0, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1348");
        int int3 = org.apache.commons.lang3.ObjectUtils.compare("", "", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1349");
        java.lang.String[] strArray4 = new java.lang.String[] { "", "", "", "hi!" };
        java.lang.String str5 = org.apache.commons.lang3.ObjectUtils.min(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "", "", "hi!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test1350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1350");
        java.lang.reflect.AnnotatedElement annotatedElement0 = null;
        java.lang.reflect.AnnotatedElement annotatedElement1 = null;
        java.lang.reflect.AnnotatedElement annotatedElement2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(annotatedElement0, annotatedElement1);
        org.junit.Assert.assertNull(annotatedElement2);
    }

    @Test
    public void test1351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1351");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) 0.0d, duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1352");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) ' ', (java.lang.Object) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1353");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) 10L, (java.lang.Object) (-1.0f));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1354");
        java.io.Serializable serializable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty((java.io.Serializable) (byte) 100);
        org.junit.Assert.assertEquals("'" + serializable1 + "' != '" + (byte) 100 + "'", serializable1, (byte) 100);
    }

    @Test
    public void test1355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1355");
        java.lang.Object[] objArray1 = new java.lang.Object[] { (-1.0f) };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[-1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[-1.0]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1356");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 100L);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 100.0f + "'", float1 == 100.0f);
    }

    @Test
    public void test1357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1357");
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
        serializableSupplierArray11[1] = supplierArray4;
        serializableSupplierArray11[2] = serializableSupplierArray8;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray18 = org.apache.commons.lang3.ObjectUtils.firstNonNull(serializableSupplierArray11);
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
        org.junit.Assert.assertNotNull(serializableSupplierArray18);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray18, new java.util.function.Supplier[] {});
    }

    @Test
    public void test1358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1358");
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray0 = null;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(serializableSupplierArray0);
        org.junit.Assert.assertNull(serializableSupplierArray1);
    }

    @Test
    public void test1359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1359");
        java.lang.AutoCloseable autoCloseable0 = null;
        java.lang.AutoCloseable autoCloseable1 = org.apache.commons.lang3.ObjectUtils.clone(autoCloseable0);
        org.junit.Assert.assertNull(autoCloseable1);
    }

    @Test
    public void test1360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1360");
        java.io.Closeable[] closeableArray0 = new java.io.Closeable[] {};
        java.io.Closeable[] closeableArray1 = new java.io.Closeable[] {};
        java.io.Closeable[] closeableArray2 = new java.io.Closeable[] {};
        java.io.Closeable[] closeableArray3 = new java.io.Closeable[] {};
        java.io.Closeable[][] closeableArray4 = new java.io.Closeable[][] { closeableArray0, closeableArray1, closeableArray2, closeableArray3 };
        java.io.Closeable[] closeableArray5 = org.apache.commons.lang3.ObjectUtils.mode(closeableArray4);
        org.junit.Assert.assertNotNull(closeableArray0);
        org.junit.Assert.assertArrayEquals(closeableArray0, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray1);
        org.junit.Assert.assertArrayEquals(closeableArray1, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray2);
        org.junit.Assert.assertArrayEquals(closeableArray2, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray3);
        org.junit.Assert.assertArrayEquals(closeableArray3, new java.io.Closeable[] {});
        org.junit.Assert.assertNotNull(closeableArray4);
        org.junit.Assert.assertNull(closeableArray5);
    }

    @Test
    public void test1361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1361");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        org.apache.commons.lang3.ObjectUtils.Null null1 = org.apache.commons.lang3.ObjectUtils.clone(null0);
        org.junit.Assert.assertNull(null1);
    }

    @Test
    public void test1362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1362");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (-1));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1" + "'", str1, "-1");
    }

    @Test
    public void test1363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1363");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder1 = null;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder2 = org.apache.commons.lang3.ObjectUtils.getIfNull(strBuilder0, strBuilder1);
        org.junit.Assert.assertNull(strBuilder2);
    }

    @Test
    public void test1364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1364");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0, (java.lang.Object) "hi!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1365");
        byte byte1 = org.apache.commons.lang3.ObjectUtils.CONST_BYTE((int) (byte) 1);
        org.junit.Assert.assertTrue("'" + byte1 + "' != '" + (byte) 1 + "'", byte1 == (byte) 1);
    }

    @Test
    public void test1366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1366");
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.constant.ConstantDesc) 0L, strSupplier1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test1367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1367");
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
    public void test1368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1368");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) (-1), (java.lang.Object) 1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1369");
        java.lang.Object[] objArray4 = new java.lang.Object[] { false, (-1.0f), 0, 1 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[false, -1.0, 0, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[false, -1.0, 0, 1]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test1370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1370");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer stringBuffer1 = null;
        java.lang.StringBuffer stringBuffer2 = org.apache.commons.lang3.ObjectUtils.getIfNull(stringBuffer0, stringBuffer1);
        org.junit.Assert.assertNull(stringBuffer2);
    }

    @Test
    public void test1371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1371");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 100.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1372");
        java.lang.StringBuffer stringBuffer0 = null;
        java.lang.StringBuffer[] stringBufferArray1 = new java.lang.StringBuffer[] { stringBuffer0 };
        java.lang.StringBuffer stringBuffer2 = org.apache.commons.lang3.ObjectUtils.max(stringBufferArray1);
        org.junit.Assert.assertNotNull(stringBufferArray1);
        org.junit.Assert.assertArrayEquals(stringBufferArray1, new java.lang.StringBuffer[] { null });
        org.junit.Assert.assertNull(stringBuffer2);
    }

    @Test
    public void test1373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1373");
        java.lang.Object[] objArray5 = new java.lang.Object[] { (short) 100, (byte) 0, "hi!", 'a', (short) -1 };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[100, 0, hi!, a, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[100, 0, hi!, a, -1]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1374");
        char[] charArray6 = new char[] { '4', ' ', ' ', ' ', '4', ' ' };
        char[] charArray13 = new char[] { '4', ' ', ' ', ' ', '4', ' ' };
        char[] charArray20 = new char[] { '4', ' ', ' ', ' ', '4', ' ' };
        char[] charArray27 = new char[] { '4', ' ', ' ', ' ', '4', ' ' };
        char[] charArray34 = new char[] { '4', ' ', ' ', ' ', '4', ' ' };
        char[][] charArray35 = new char[][] { charArray6, charArray13, charArray20, charArray27, charArray34 };
        char[] charArray37 = new char[] { '4' };
        char[][] charArray38 = new char[][] { charArray37 };
        char[][] charArray39 = org.apache.commons.lang3.ObjectUtils.getIfNull(charArray35, charArray38);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { '4', ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { '4', ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray27);
        org.junit.Assert.assertArrayEquals(charArray27, new char[] { '4', ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { '4', ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray35);
        org.junit.Assert.assertNotNull(charArray37);
        org.junit.Assert.assertArrayEquals(charArray37, new char[] { '4' });
        org.junit.Assert.assertNotNull(charArray38);
        org.junit.Assert.assertNotNull(charArray39);
    }

    @Test
    public void test1375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1375");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 100L, false };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[100, false]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[100, false]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1376");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 100);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100" + "'", str1, "100");
    }

    @Test
    public void test1377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1377");
        java.lang.String[] strArray2 = new java.lang.String[] { "", "hi!" };
        java.lang.String str3 = org.apache.commons.lang3.ObjectUtils.median(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1378");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 0.0f, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0.0" + "'", str2, "0.0");
    }

    @Test
    public void test1379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1379");
        java.lang.StringBuilder[] stringBuilderArray0 = new java.lang.StringBuilder[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.StringBuilder stringBuilder1 = org.apache.commons.lang3.ObjectUtils.median(stringBuilderArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The validated array is empty");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(stringBuilderArray0);
        org.junit.Assert.assertArrayEquals(stringBuilderArray0, new java.lang.StringBuilder[] {});
    }

    @Test
    public void test1380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1380");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier<java.lang.String> strSupplier3 = null;
        java.lang.String str4 = org.apache.commons.lang3.ObjectUtils.toString((java.util.function.Supplier<java.io.Serializable>[]) supplierArray1, strSupplier3);
        org.junit.Assert.assertNotNull(supplierArray1);
        org.junit.Assert.assertArrayEquals(supplierArray1, new java.util.function.Supplier[] {});
        org.junit.Assert.assertNotNull(serializableSupplierArray2);
        org.junit.Assert.assertArrayEquals(serializableSupplierArray2, new java.util.function.Supplier[] {});
    }

    @Test
    public void test1381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1381");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1382");
        java.lang.Object[] objArray3 = new java.lang.Object[] { ' ', 10L, true };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[ , 10, true]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[ , 10, true]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1383");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray1 = new java.lang.reflect.GenericDeclaration[] { genericDeclaration0 };
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray2 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(genericDeclarationArray1);
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[] { null });
        org.junit.Assert.assertNotNull(genericDeclarationArray2);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray2, new java.lang.reflect.GenericDeclaration[] { null });
    }

    @Test
    public void test1384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1384");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.equals((java.lang.Object) 0.0f, (java.lang.Object) "hi!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1385");
        java.util.stream.IntStream intStream0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.util.stream.IntStream intStream1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(intStream0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1386");
        java.lang.Object[] objArray1 = new java.lang.Object[] { true };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[true]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[true]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1387");
        java.lang.Object obj0 = null;
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex(obj0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1388");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1389");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (byte) 0, 0L };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0, 0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1390");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) 1, (byte) 1, 100, (-1.0f), true, (byte) 100 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[1, 1, 100, -1.0, true, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[1, 1, 100, -1.0, true, 100]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1391");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityHashCodeHex((java.lang.Object) '#');
// flaky "20) test1391(org.apache.commons.lang3.ObjectUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3a2dd6b9" + "'", str1, "3a2dd6b9");
    }

    @Test
    public void test1392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1392");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) 10);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 10 + "'", short1 == (short) 10);
    }

    @Test
    public void test1393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1393");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils objectUtils1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(objectUtils0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1394");
        java.util.Iterator<java.lang.String> strItor0 = null;
        java.util.Iterator<java.lang.String> strItor1 = null;
        java.util.Iterator<java.lang.String> strItor2 = org.apache.commons.lang3.ObjectUtils.getIfNull(strItor0, strItor1);
        org.junit.Assert.assertNull(strItor2);
    }

    @Test
    public void test1395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1395");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (byte) 0);
    }

    @Test
    public void test1396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1396");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) "hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1397");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT(10);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 10 + "'", short1 == (short) 10);
    }

    @Test
    public void test1398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1398");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1399");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 10.0d, ' ', (byte) 1 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[10.0,  , 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[10.0,  , 1]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1400");
        java.lang.constant.ConstantDesc constantDesc2 = org.apache.commons.lang3.ObjectUtils.getIfNull((java.lang.constant.ConstantDesc) 100.0f, (java.lang.constant.ConstantDesc) 1.0f);
        org.junit.Assert.assertEquals("'" + constantDesc2 + "' != '" + 100.0f + "'", constantDesc2, 100.0f);
    }

    @Test
    public void test1401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1401");
        org.apache.commons.lang3.ObjectUtils.Null[] nullArray0 = new org.apache.commons.lang3.ObjectUtils.Null[] {};
        org.apache.commons.lang3.ObjectUtils.Null null1 = org.apache.commons.lang3.ObjectUtils.mode(nullArray0);
        org.junit.Assert.assertNotNull(nullArray0);
        org.junit.Assert.assertArrayEquals(nullArray0, new org.apache.commons.lang3.ObjectUtils.Null[] {});
        org.junit.Assert.assertNull(null1);
    }

    @Test
    public void test1402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1402");
        java.lang.Object[] objArray2 = new java.lang.Object[] { true, 1 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[true, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[true, 1]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1403");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) 100);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 100 + "'", short1 == (short) 100);
    }

    @Test
    public void test1404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1404");
        java.util.function.Supplier<java.io.Closeable[]> closeableArraySupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Closeable[]>[] closeableArraySupplierArray3 = (java.util.function.Supplier<java.io.Closeable[]>[]) supplierArray2;
        closeableArraySupplierArray3[0] = closeableArraySupplier0;
        java.io.Closeable[] closeableArray6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(closeableArraySupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(closeableArraySupplierArray3);
        org.junit.Assert.assertArrayEquals(closeableArraySupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(closeableArray6);
    }

    @Test
    public void test1405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1405");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST((int) ' ');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 32 + "'", int1 == 32);
    }

    @Test
    public void test1406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1406");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1407");
        java.lang.Object[] objArray5 = new java.lang.Object[] { "", 10.0f, 1L, (short) -1, true };
        boolean boolean6 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray5);
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[, 10.0, 1, -1, true]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[, 10.0, 1, -1, true]");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test1408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1408");
        java.lang.Object[] objArray2 = new java.lang.Object[] { (-1.0f), false };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[-1.0, false]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[-1.0, false]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1409");
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) (byte) 10, "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10" + "'", str2, "10");
    }

    @Test
    public void test1410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1410");
        java.lang.Object[] objArray0 = new java.lang.Object[] {};
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.allNull(objArray0);
        org.junit.Assert.assertNotNull(objArray0);
        org.junit.Assert.assertArrayEquals(objArray0, new java.lang.Object[] {});
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1411");
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder0 = null;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder1 = org.apache.commons.lang3.ObjectUtils.CONST(strBuilder0);
        org.junit.Assert.assertNull(strBuilder1);
    }

    @Test
    public void test1412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1412");
        java.lang.String[] strArray0 = null;
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.min(strArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test1413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1413");
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.notEqual((java.lang.Object) (-1), (java.lang.Object) (-1.0d));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1414");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.toString((java.lang.Object) 100L);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100" + "'", str1, "100");
    }

    @Test
    public void test1415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1415");
        java.util.stream.IntStream intStream0 = null;
        java.util.stream.IntStream intStream1 = null;
        java.util.stream.IntStream intStream2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(intStream0, intStream1);
        org.junit.Assert.assertNull(intStream2);
    }

    @Test
    public void test1416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1416");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 10.0f);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1417");
        int int3 = org.apache.commons.lang3.ObjectUtils.compare("hi!", "", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test1418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1418");
        java.lang.Object[] objArray6 = new java.lang.Object[] { (short) 1, (byte) 1, (short) 10, (byte) 10, 10, 10L };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[1, 1, 10, 10, 10, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[1, 1, 10, 10, 10, 10]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1419");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 0L);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1420");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1421");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 10.0f);
    }

    @Test
    public void test1422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1422");
        java.lang.Object obj1 = org.apache.commons.lang3.ObjectUtils.clone((java.lang.Object) 1);
        org.junit.Assert.assertNull(obj1);
    }

    @Test
    public void test1423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1423");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(wildcardClassOfField0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1424");
        java.lang.Cloneable cloneable0 = null;
        java.lang.Class<java.lang.Cloneable> cloneableClass1 = org.apache.commons.lang3.ObjectUtils.getClass(cloneable0);
        org.junit.Assert.assertNull(cloneableClass1);
    }

    @Test
    public void test1425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1425");
        java.lang.invoke.TypeDescriptor typeDescriptor0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.invoke.TypeDescriptor typeDescriptor2 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(typeDescriptor0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: ");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1426");
        java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream> intBaseStream0 = null;
        java.lang.Class<java.util.stream.BaseStream<java.lang.Integer, java.util.stream.IntStream>> intBaseStreamClass1 = org.apache.commons.lang3.ObjectUtils.getClass(intBaseStream0);
        org.junit.Assert.assertNull(intBaseStreamClass1);
    }

    @Test
    public void test1427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1427");
        java.lang.invoke.TypeDescriptor.OfField<java.lang.Class<?>> wildcardClassOfField0 = null;
        java.util.function.Supplier<java.lang.String> strSupplier1 = null;
        java.lang.String str2 = org.apache.commons.lang3.ObjectUtils.toString(wildcardClassOfField0, strSupplier1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1428");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST(0.0d);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 0.0d + "'", double1 == 0.0d);
    }

    @Test
    public void test1429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1429");
        java.lang.Object[] objArray4 = new java.lang.Object[] { (-1.0f), 10.0d, '#', (-1.0d) };
        java.lang.Object[] objArray5 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[-1.0, 10.0, #, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[-1.0, 10.0, #, -1.0]");
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray5), "[-1.0, 10.0, #, -1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray5), "[-1.0, 10.0, #, -1.0]");
    }

    @Test
    public void test1430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1430");
        int int1 = org.apache.commons.lang3.ObjectUtils.CONST(1);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1 + "'", int1 == 1);
    }

    @Test
    public void test1431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1431");
        java.lang.String[] strArray6 = new java.lang.String[] { "", "", "", "", "", "hi!" };
        java.lang.String str7 = org.apache.commons.lang3.ObjectUtils.median(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "", "", "", "", "hi!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test1432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1432");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder stringBuilder1 = org.apache.commons.lang3.ObjectUtils.CONST(stringBuilder0);
        org.junit.Assert.assertNull(stringBuilder1);
    }

    @Test
    public void test1433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1433");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1434");
        java.lang.reflect.GenericDeclaration genericDeclaration0 = null;
        java.lang.reflect.GenericDeclaration genericDeclaration1 = null;
        java.lang.reflect.GenericDeclaration genericDeclaration2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(genericDeclaration0, genericDeclaration1);
        org.junit.Assert.assertNull(genericDeclaration2);
    }

    @Test
    public void test1435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1435");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) 100.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1436");
        java.lang.Object[] objArray2 = new java.lang.Object[] { '4', 10 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[4, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[4, 10]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1437");
        java.io.Flushable[] flushableArray0 = new java.io.Flushable[] {};
        java.io.Flushable flushable1 = org.apache.commons.lang3.ObjectUtils.firstNonNull(flushableArray0);
        org.junit.Assert.assertNotNull(flushableArray0);
        org.junit.Assert.assertArrayEquals(flushableArray0, new java.io.Flushable[] {});
        org.junit.Assert.assertNull(flushable1);
    }

    @Test
    public void test1438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1438");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST((short) 1);
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) 1 + "'", short1 == (short) 1);
    }

    @Test
    public void test1439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1439");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils objectUtils1 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(objectUtils0);
        org.junit.Assert.assertNull(objectUtils1);
    }

    @Test
    public void test1440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1440");
        org.apache.commons.lang3.ObjectUtils.Null null0 = null;
        java.lang.Class<org.apache.commons.lang3.ObjectUtils.Null> nullClass1 = org.apache.commons.lang3.ObjectUtils.getClass(null0);
        org.junit.Assert.assertNull(nullClass1);
    }

    @Test
    public void test1441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1441");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 100.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1442");
        java.lang.StringBuilder stringBuilder0 = null;
        java.lang.StringBuilder stringBuilder1 = null;
        int int3 = org.apache.commons.lang3.ObjectUtils.compare(stringBuilder0, stringBuilder1, true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test1443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1443");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (byte) 0);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 0.0f + "'", float1 == 0.0f);
    }

    @Test
    public void test1444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1444");
        java.lang.Object[] objArray1 = new java.lang.Object[] { ' ' };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[ ]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[ ]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1445");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1446");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) ' ', duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1447");
        java.lang.CharSequence charSequence1 = org.apache.commons.lang3.ObjectUtils.clone((java.lang.CharSequence) "hi!");
        org.junit.Assert.assertNull(charSequence1);
    }

    @Test
    public void test1448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1448");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1449");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1450");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1451");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) (byte) 100);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 100.0d + "'", double1 == 100.0d);
    }

    @Test
    public void test1452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1452");
        java.lang.constant.ConstantDesc constantDesc2 = org.apache.commons.lang3.ObjectUtils.defaultIfNull((java.lang.constant.ConstantDesc) 1.0f, (java.lang.constant.ConstantDesc) 100.0f);
        org.junit.Assert.assertEquals("'" + constantDesc2 + "' != '" + 1.0f + "'", constantDesc2, 1.0f);
    }

    @Test
    public void test1453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1453");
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
    public void test1454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1454");
        java.lang.Object[] objArray6 = new java.lang.Object[] { true, 1.0d, 0.0d, 1L, (-1L), (short) -1 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[true, 1.0, 0.0, 1, -1, -1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[true, 1.0, 0.0, 1, -1, -1]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1455");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1456");
        java.lang.String str1 = org.apache.commons.lang3.ObjectUtils.identityToString((java.lang.Object) 10);
    }

    @Test
    public void test1457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1457");
        java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]> serializableSupplierArraySupplier0 = null;
        java.util.function.Supplier[] supplierArray2 = new java.util.function.Supplier[1];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[] supplierArraySupplierArray3 = (java.util.function.Supplier<java.util.function.Supplier<java.io.Serializable>[][]>[]) supplierArray2;
        supplierArraySupplierArray3[0] = serializableSupplierArraySupplier0;
        java.util.function.Supplier<java.io.Serializable>[][] serializableSupplierArray6 = org.apache.commons.lang3.ObjectUtils.getFirstNonNull(supplierArraySupplierArray3);
        org.junit.Assert.assertNotNull(supplierArray2);
        org.junit.Assert.assertArrayEquals(supplierArray2, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNotNull(supplierArraySupplierArray3);
        org.junit.Assert.assertArrayEquals(supplierArraySupplierArray3, new java.util.function.Supplier[] { null });
        org.junit.Assert.assertNull(serializableSupplierArray6);
    }

    @Test
    public void test1458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1458");
        java.lang.Object[] objArray4 = new java.lang.Object[] { (-1L), (short) -1, (short) 100, 'a' };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[-1, -1, 100, a]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[-1, -1, 100, a]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1459");
        java.lang.StringBuffer stringBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuffer0, (java.lang.Object) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuffer.length()\" because \"buffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1460");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 100L, (short) 10, 100 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.allNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[100, 10, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[100, 10, 100]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1461");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1462");
        java.time.Duration duration1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.wait((java.lang.Object) (-1L), duration1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalMonitorStateException; message: current thread is not owner");
        } catch (java.lang.IllegalMonitorStateException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1463");
        java.lang.Object[] objArray6 = new java.lang.Object[] { ' ', 0.0f, (short) 100, 0L, "", (short) 100 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[ , 0.0, 100, 0, , 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[ , 0.0, 100, 0, , 100]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1464");
        java.lang.Cloneable[] cloneableArray0 = null;
        java.lang.Cloneable cloneable1 = org.apache.commons.lang3.ObjectUtils.mode(cloneableArray0);
        org.junit.Assert.assertNull(cloneable1);
    }

    @Test
    public void test1465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1465");
        java.lang.StringBuilder[] stringBuilderArray0 = new java.lang.StringBuilder[] {};
        java.lang.StringBuilder stringBuilder1 = org.apache.commons.lang3.ObjectUtils.max(stringBuilderArray0);
        org.junit.Assert.assertNotNull(stringBuilderArray0);
        org.junit.Assert.assertArrayEquals(stringBuilderArray0, new java.lang.StringBuilder[] {});
        org.junit.Assert.assertNull(stringBuilder1);
    }

    @Test
    public void test1466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1466");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((-1.0f));
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + (-1.0f) + "'", float1 == (-1.0f));
    }

    @Test
    public void test1467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1467");
        java.lang.Object[] objArray4 = new java.lang.Object[] { '#', (-1.0d), (short) 100, 10 };
        boolean boolean5 = org.apache.commons.lang3.ObjectUtils.allNull(objArray4);
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray4), "[#, -1.0, 100, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray4), "[#, -1.0, 100, 10]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1468");
        org.apache.commons.lang3.builder.Builder[] builderArray1 = new org.apache.commons.lang3.builder.Builder[0];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.builder.Builder<java.lang.String>[] strBuilderArray2 = (org.apache.commons.lang3.builder.Builder<java.lang.String>[]) builderArray1;
        org.apache.commons.lang3.builder.Builder<java.lang.String> strBuilder3 = org.apache.commons.lang3.ObjectUtils.mode((org.apache.commons.lang3.builder.Builder<java.lang.String>[]) builderArray1);
        org.junit.Assert.assertNotNull(builderArray1);
        org.junit.Assert.assertArrayEquals(builderArray1, new org.apache.commons.lang3.builder.Builder[] {});
        org.junit.Assert.assertNotNull(strBuilderArray2);
        org.junit.Assert.assertArrayEquals(strBuilderArray2, new org.apache.commons.lang3.builder.Builder[] {});
        org.junit.Assert.assertNull(strBuilder3);
    }

    @Test
    public void test1469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1469");
        java.util.ListIterator<java.lang.String> strItor0 = null;
        java.util.ListIterator<java.lang.String> strItor1 = org.apache.commons.lang3.ObjectUtils.clone(strItor0);
        org.junit.Assert.assertNull(strItor1);
    }

    @Test
    public void test1470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1470");
        java.lang.Object[] objArray2 = new java.lang.Object[] { 0L, (short) 0 };
        boolean boolean3 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray2);
        org.junit.Assert.assertNotNull(objArray2);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray2), "[0, 0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray2), "[0, 0]");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1471");
        org.apache.commons.lang3.text.StrTokenizer strTokenizer0 = null;
        org.apache.commons.lang3.text.StrTokenizer strTokenizer1 = null;
        org.apache.commons.lang3.text.StrTokenizer strTokenizer2 = org.apache.commons.lang3.ObjectUtils.getIfNull(strTokenizer0, strTokenizer1);
        org.junit.Assert.assertNull(strTokenizer2);
    }

    @Test
    public void test1472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1472");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 100.0f, (byte) 1, '4', 0, 10, (short) 1 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[100.0, 1, 4, 0, 10, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[100.0, 1, 4, 0, 10, 1]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1473");
        java.lang.StringBuilder stringBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(stringBuilder0, (java.lang.Object) 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.StringBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1474");
        java.lang.Object[] objArray6 = new java.lang.Object[] { 100L, (short) 1, "", 10L, (byte) 1, 100 };
        boolean boolean7 = org.apache.commons.lang3.ObjectUtils.allNotNull(objArray6);
        org.junit.Assert.assertNotNull(objArray6);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray6), "[100, 1, , 10, 1, 100]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray6), "[100, 1, , 10, 1, 100]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test1475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1475");
        org.apache.commons.lang3.text.StrBuilder strBuilder0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(strBuilder0, (java.lang.Object) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.lang3.text.StrBuilder.length()\" because \"builder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1476");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST((double) 1L);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 1.0d + "'", double1 == 1.0d);
    }

    @Test
    public void test1477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1477");
        short short1 = org.apache.commons.lang3.ObjectUtils.CONST_SHORT((-1));
        org.junit.Assert.assertTrue("'" + short1 + "' != '" + (short) -1 + "'", short1 == (short) -1);
    }

    @Test
    public void test1478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1478");
        java.lang.Object[] objArray3 = new java.lang.Object[] { 0L, (-1.0f), 1.0f };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[0, -1.0, 1.0]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[0, -1.0, 1.0]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test1479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1479");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 100L);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1480");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) 100);
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + 100.0f + "'", float1 == 100.0f);
    }

    @Test
    public void test1481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1481");
        java.util.function.Supplier[] supplierArray1 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray2 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray1;
        java.util.function.Supplier[] supplierArray4 = new java.util.function.Supplier[0];
        @SuppressWarnings("unchecked")
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray5 = (java.util.function.Supplier<java.io.Serializable>[]) supplierArray4;
        java.util.function.Supplier<java.io.Serializable>[] serializableSupplierArray6 = org.apache.commons.lang3.ObjectUtils.defaultIfNull(serializableSupplierArray2, serializableSupplierArray5);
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
    public void test1482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1482");
        char[][] charArray0 = null;
        char[][] charArray1 = org.apache.commons.lang3.ObjectUtils.clone(charArray0);
        org.junit.Assert.assertNull(charArray1);
    }

    @Test
    public void test1483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1483");
        java.lang.StringBuffer[] stringBufferArray0 = new java.lang.StringBuffer[] {};
        java.lang.StringBuffer stringBuffer1 = org.apache.commons.lang3.ObjectUtils.max(stringBufferArray0);
        org.junit.Assert.assertNotNull(stringBufferArray0);
        org.junit.Assert.assertArrayEquals(stringBufferArray0, new java.lang.StringBuffer[] {});
        org.junit.Assert.assertNull(stringBuffer1);
    }

    @Test
    public void test1484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1484");
        java.lang.Cloneable cloneable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Cloneable cloneable1 = org.apache.commons.lang3.ObjectUtils.requireNonEmpty(cloneable0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: object");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1485");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1486");
        java.lang.Object[] objArray3 = new java.lang.Object[] { (byte) -1, 1, (byte) 10 };
        boolean boolean4 = org.apache.commons.lang3.ObjectUtils.anyNotNull(objArray3);
        org.junit.Assert.assertNotNull(objArray3);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray3), "[-1, 1, 10]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray3), "[-1, 1, 10]");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1487");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) ' ');
    }

    @Test
    public void test1488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1488");
        float float1 = org.apache.commons.lang3.ObjectUtils.CONST((float) (-1L));
        org.junit.Assert.assertTrue("'" + float1 + "' != '" + (-1.0f) + "'", float1 == (-1.0f));
    }

    @Test
    public void test1489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1489");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isNotEmpty((java.lang.Object) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1490");
        double double1 = org.apache.commons.lang3.ObjectUtils.CONST(10.0d);
        org.junit.Assert.assertTrue("'" + double1 + "' != '" + 10.0d + "'", double1 == 10.0d);
    }

    @Test
    public void test1491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1491");
        java.lang.StringBuilder[] stringBuilderArray0 = null;
        java.lang.Class<java.lang.StringBuilder[]> stringBuilderArrayClass1 = org.apache.commons.lang3.ObjectUtils.getClass(stringBuilderArray0);
        org.junit.Assert.assertNull(stringBuilderArrayClass1);
    }

    @Test
    public void test1492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1492");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isEmpty((java.lang.Object) 1L);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1493");
        org.apache.commons.lang3.text.StrBuilder strBuilder1 = new org.apache.commons.lang3.text.StrBuilder((int) (byte) 10);
    }

    @Test
    public void test1494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1494");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils0 };
        org.apache.commons.lang3.ObjectUtils objectUtils2 = org.apache.commons.lang3.ObjectUtils.mode(objectUtilsArray1);
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNull(objectUtils2);
    }

    @Test
    public void test1495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1495");
        java.lang.reflect.Type type0 = null;
        java.lang.Class<java.lang.reflect.Type> typeClass1 = org.apache.commons.lang3.ObjectUtils.getClass(type0);
        org.junit.Assert.assertNull(typeClass1);
    }

    @Test
    public void test1496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1496");
        java.lang.Object[] objArray1 = new java.lang.Object[] { 'a' };
        boolean boolean2 = org.apache.commons.lang3.ObjectUtils.allNull(objArray1);
        org.junit.Assert.assertNotNull(objArray1);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray1), "[a]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray1), "[a]");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1497");
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray0 = new java.lang.reflect.GenericDeclaration[] {};
        java.lang.reflect.GenericDeclaration genericDeclaration1 = null;
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray2 = new java.lang.reflect.GenericDeclaration[] { genericDeclaration1 };
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray3 = org.apache.commons.lang3.ObjectUtils.getIfNull(genericDeclarationArray0, genericDeclarationArray2);
        org.junit.Assert.assertNotNull(genericDeclarationArray0);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray0, new java.lang.reflect.GenericDeclaration[] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray2);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray2, new java.lang.reflect.GenericDeclaration[] { null });
        org.junit.Assert.assertNotNull(genericDeclarationArray3);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray3, new java.lang.reflect.GenericDeclaration[] {});
    }

    @Test
    public void test1498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1498");
        java.lang.Appendable appendable0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.ObjectUtils.identityToString(appendable0, (java.lang.Object) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Appendable.append(java.lang.CharSequence)\" because \"appendable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1499");
        org.apache.commons.lang3.ObjectUtils objectUtils0 = null;
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray1 = new org.apache.commons.lang3.ObjectUtils[] { objectUtils0 };
        org.apache.commons.lang3.ObjectUtils[] objectUtilsArray2 = org.apache.commons.lang3.ObjectUtils.cloneIfPossible(objectUtilsArray1);
        org.junit.Assert.assertNotNull(objectUtilsArray1);
        org.junit.Assert.assertArrayEquals(objectUtilsArray1, new org.apache.commons.lang3.ObjectUtils[] { null });
        org.junit.Assert.assertNotNull(objectUtilsArray2);
        org.junit.Assert.assertArrayEquals(objectUtilsArray2, new org.apache.commons.lang3.ObjectUtils[] { null });
    }

    @Test
    public void test1500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ObjectUtilsRandoopTest2.test1500");
        boolean boolean1 = org.apache.commons.lang3.ObjectUtils.isArray((java.lang.Object) 'a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }
}
