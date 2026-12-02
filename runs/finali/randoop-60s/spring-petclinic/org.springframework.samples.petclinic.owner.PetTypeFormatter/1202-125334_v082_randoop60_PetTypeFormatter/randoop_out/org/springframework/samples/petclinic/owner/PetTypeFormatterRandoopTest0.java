package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class PetTypeFormatterRandoopTest0 {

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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test001");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        java.lang.Class<?> wildcardClass2 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test002");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        java.util.Locale locale3 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType4 = petTypeFormatter1.parse("", locale3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test003");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.lang.Class<?> wildcardClass13 = petType6.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test004");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test005");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.Class<?> wildcardClass5 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test006");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.util.Locale locale7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType8 = petTypeFormatter1.parse("hi!", locale7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test007");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.util.Locale locale14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType15 = petTypeFormatter1.parse("hi!", locale14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test008");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        java.util.Locale locale22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType23 = petTypeFormatter1.parse("", locale22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test009");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        java.lang.String str6 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test010");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        java.lang.Integer int12 = petType6.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test011");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.String str5 = petType0.toString();
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test012");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.util.Locale locale14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType15 = petTypeFormatter1.parse("", locale14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test013");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        java.util.Locale locale13 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType14 = petTypeFormatter1.parse("hi!", locale13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test014");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        java.lang.String str7 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test015");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test016");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test017");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        java.util.Locale locale15 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType16 = petTypeFormatter1.parse("hi!", locale15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test018");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.lang.Class<?> wildcardClass13 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test019");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.Class<?> wildcardClass4 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test020");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        java.util.Locale locale18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType19 = petTypeFormatter1.parse("hi!", locale18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test021");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        java.util.Locale locale31 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType32 = petTypeFormatter1.parse("hi!", locale31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test022");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Class<?> wildcardClass2 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test023");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        java.lang.Class<?> wildcardClass12 = petType6.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test024");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        petType0.setId((java.lang.Integer) 0);
        petType0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test025");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Class<?> wildcardClass2 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test026");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.util.Locale locale14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType15 = petTypeFormatter1.parse("<null>", locale14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test027");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.getName();
        petType0.setName("hi!");
        boolean boolean7 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test028");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.getName();
        java.lang.Class<?> wildcardClass5 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test029");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository17 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter18 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository17);
        org.springframework.samples.petclinic.owner.PetType petType19 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int20 = petType19.getId();
        java.util.Locale locale21 = null;
        java.lang.String str22 = petTypeFormatter18.print(petType19, locale21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str24 = petType23.getName();
        boolean boolean25 = petType23.isNew();
        java.lang.Integer int26 = petType23.getId();
        java.lang.String str27 = petType23.toString();
        java.lang.String str28 = petType23.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter18.print(petType23, locale29);
        org.springframework.samples.petclinic.owner.PetType petType31 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter18.print(petType31, locale32);
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter1.print(petType31, locale34);
        java.lang.Class<?> wildcardClass36 = petType31.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass36);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test030");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.Class<?> wildcardClass7 = petType2.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test031");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setName("hi!");
        boolean boolean7 = petType0.isNew();
        java.lang.String str8 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test032");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        java.lang.String str14 = petType6.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test033");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setName("hi!");
        boolean boolean9 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test034");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        java.lang.Class<?> wildcardClass12 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test035");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        java.lang.Class<?> wildcardClass14 = petType6.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test036");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.toString();
        boolean boolean8 = petType0.isNew();
        java.lang.String str9 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test037");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.getName();
        petType0.setName("");
        boolean boolean10 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test038");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        boolean boolean32 = petType20.isNew();
        java.lang.Class<?> wildcardClass33 = petType20.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test039");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository17 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter18 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository17);
        org.springframework.samples.petclinic.owner.PetType petType19 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int20 = petType19.getId();
        java.util.Locale locale21 = null;
        java.lang.String str22 = petTypeFormatter18.print(petType19, locale21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str24 = petType23.getName();
        boolean boolean25 = petType23.isNew();
        java.lang.Integer int26 = petType23.getId();
        java.lang.String str27 = petType23.toString();
        java.lang.String str28 = petType23.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter18.print(petType23, locale29);
        org.springframework.samples.petclinic.owner.PetType petType31 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter18.print(petType31, locale32);
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter1.print(petType31, locale34);
        java.util.Locale locale37 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType38 = petTypeFormatter1.parse("hi!", locale37);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test040");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.lang.String str13 = petType6.getName();
        petType6.setId((java.lang.Integer) 10);
        boolean boolean16 = petType6.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test041");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Class<?> wildcardClass4 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test042");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.toString();
        boolean boolean8 = petType0.isNew();
        java.lang.Class<?> wildcardClass9 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test043");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        java.lang.Class<?> wildcardClass14 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test044");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.util.Locale locale21 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType22 = petTypeFormatter1.parse("hi!", locale21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test045");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.util.Locale locale21 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType22 = petTypeFormatter1.parse("<null>", locale21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test046");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.getName();
        petType0.setName("hi!");
        java.lang.String str7 = petType0.getName();
        java.lang.String str8 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test047");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        java.lang.Integer int6 = petType0.getId();
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test048");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.getName();
        petType0.setName("");
        java.lang.String str10 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test049");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        java.lang.Integer int7 = petType0.getId();
        petType0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test050");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        java.lang.Integer int7 = petType0.getId();
        java.lang.Integer int8 = petType0.getId();
        boolean boolean9 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test051");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        petType2.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test052");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.String str8 = petType2.toString();
        petType2.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test053");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("hi!");
        java.lang.String str5 = petType0.toString();
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test054");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.Integer int18 = petType14.getId();
        petType14.setId((java.lang.Integer) 10);
        java.lang.Integer int21 = petType14.getId();
        java.lang.Integer int22 = petType14.getId();
        java.util.Locale locale23 = null;
        java.lang.String str24 = petTypeFormatter1.print(petType14, locale23);
        org.springframework.samples.petclinic.owner.PetType petType25 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int26 = petType25.getId();
        java.lang.Integer int27 = petType25.getId();
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType25, locale28);
        java.lang.Class<?> wildcardClass30 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "<null>" + "'", str29, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass30);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test055");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        petType0.setId((java.lang.Integer) 0);
        boolean boolean4 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test056");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        boolean boolean32 = petType20.isNew();
        java.lang.Integer int33 = petType20.getId();
        java.lang.Class<?> wildcardClass34 = petType20.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 10 + "'", int33 == 10);
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test057");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter22 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int24 = petType23.getId();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter22.print(petType23, locale25);
        org.springframework.samples.petclinic.owner.PetType petType27 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int28 = petType27.getId();
        petType27.setId((java.lang.Integer) 0);
        petType27.setName("");
        java.util.Locale locale33 = null;
        java.lang.String str34 = petTypeFormatter22.print(petType27, locale33);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository35 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter36 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository35);
        org.springframework.samples.petclinic.owner.PetType petType37 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int38 = petType37.getId();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter36.print(petType37, locale39);
        org.springframework.samples.petclinic.owner.PetType petType41 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str42 = petType41.getName();
        boolean boolean43 = petType41.isNew();
        java.lang.Integer int44 = petType41.getId();
        java.lang.String str45 = petType41.toString();
        java.util.Locale locale46 = null;
        java.lang.String str47 = petTypeFormatter36.print(petType41, locale46);
        java.lang.String str48 = petType41.getName();
        petType41.setId((java.lang.Integer) 10);
        java.util.Locale locale51 = null;
        java.lang.String str52 = petTypeFormatter22.print(petType41, locale51);
        boolean boolean53 = petType41.isNew();
        java.util.Locale locale54 = null;
        java.lang.String str55 = petTypeFormatter1.print(petType41, locale54);
        boolean boolean56 = petType41.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNull(int38);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "<null>" + "'", str45, "<null>");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "<null>" + "'", str52, "<null>");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "<null>" + "'", str55, "<null>");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test058");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setName("hi!");
        boolean boolean7 = petType0.isNew();
        petType0.setName("<null>");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test059");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.Integer int8 = petType0.getId();
        petType0.setId((java.lang.Integer) 1);
        java.lang.String str11 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test060");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.String str18 = petType14.toString();
        java.lang.String str19 = petType14.getName();
        boolean boolean20 = petType14.isNew();
        java.lang.String str21 = petType14.getName();
        java.util.Locale locale22 = null;
        java.lang.String str23 = petTypeFormatter1.print(petType14, locale22);
        java.util.Locale locale25 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType26 = petTypeFormatter1.parse("", locale25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "<null>" + "'", str23, "<null>");
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test061");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int13 = petType12.getId();
        petType12.setId((java.lang.Integer) 0);
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter1.print(petType12, locale17);
        java.lang.String str19 = petType12.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test062");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter22 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int24 = petType23.getId();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter22.print(petType23, locale25);
        org.springframework.samples.petclinic.owner.PetType petType27 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int28 = petType27.getId();
        petType27.setId((java.lang.Integer) 0);
        petType27.setName("");
        java.util.Locale locale33 = null;
        java.lang.String str34 = petTypeFormatter22.print(petType27, locale33);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository35 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter36 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository35);
        org.springframework.samples.petclinic.owner.PetType petType37 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int38 = petType37.getId();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter36.print(petType37, locale39);
        org.springframework.samples.petclinic.owner.PetType petType41 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str42 = petType41.getName();
        boolean boolean43 = petType41.isNew();
        java.lang.Integer int44 = petType41.getId();
        java.lang.String str45 = petType41.toString();
        java.util.Locale locale46 = null;
        java.lang.String str47 = petTypeFormatter36.print(petType41, locale46);
        java.lang.String str48 = petType41.getName();
        petType41.setId((java.lang.Integer) 10);
        java.util.Locale locale51 = null;
        java.lang.String str52 = petTypeFormatter22.print(petType41, locale51);
        boolean boolean53 = petType41.isNew();
        java.util.Locale locale54 = null;
        java.lang.String str55 = petTypeFormatter1.print(petType41, locale54);
        java.lang.String str56 = petType41.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNull(int38);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "<null>" + "'", str45, "<null>");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "<null>" + "'", str52, "<null>");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "<null>" + "'", str55, "<null>");
        org.junit.Assert.assertNull(str56);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test063");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.lang.String str13 = petType6.getName();
        petType6.setId((java.lang.Integer) 10);
        petType6.setName("");
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test064");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        java.lang.Integer int5 = petType0.getId();
        java.lang.String str6 = petType0.getName();
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test065");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.String str7 = petType0.toString();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test066");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository28 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter29 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository28);
        org.springframework.samples.petclinic.owner.PetType petType30 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int31 = petType30.getId();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter29.print(petType30, locale32);
        java.lang.String str34 = petType30.getName();
        petType30.setName("hi!");
        petType30.setName("hi!");
        boolean boolean39 = petType30.isNew();
        java.util.Locale locale40 = null;
        java.lang.String str41 = petTypeFormatter1.print(petType30, locale40);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(int31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "hi!" + "'", str41, "hi!");
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test067");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        java.lang.Integer int28 = petType21.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(int28);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test068");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        java.lang.Integer int6 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        petType0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test069");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int6 = petType0.getId();
        java.lang.Integer int7 = petType0.getId();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test070");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.String str8 = petType2.toString();
        java.lang.Integer int9 = petType2.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(int9);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test071");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        petType2.setId((java.lang.Integer) 100);
        boolean boolean8 = petType2.isNew();
        petType2.setId((java.lang.Integer) 0);
        java.lang.Class<?> wildcardClass11 = petType2.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test072");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.Integer int18 = petType14.getId();
        petType14.setId((java.lang.Integer) 10);
        java.lang.Integer int21 = petType14.getId();
        java.lang.Integer int22 = petType14.getId();
        java.util.Locale locale23 = null;
        java.lang.String str24 = petTypeFormatter1.print(petType14, locale23);
        java.util.Locale locale26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType27 = petTypeFormatter1.parse("<null>", locale26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test073");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        boolean boolean32 = petType20.isNew();
        petType20.setId((java.lang.Integer) 10);
        java.lang.String str35 = petType20.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test074");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        java.lang.String str13 = petType6.getName();
        petType6.setId((java.lang.Integer) 10);
        java.lang.Class<?> wildcardClass16 = petType6.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test075");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        java.lang.Integer int6 = petType0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test076");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.toString();
        boolean boolean8 = petType0.isNew();
        java.lang.String str9 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "<null>" + "'", str9, "<null>");
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test077");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        petType0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test078");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        petType20.setName("hi!");
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test079");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        java.util.Locale locale15 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType16 = petTypeFormatter1.parse("<null>", locale15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test080");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        java.util.Locale locale31 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType32 = petTypeFormatter1.parse("", locale31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test081");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        java.util.Locale locale33 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType34 = petTypeFormatter1.parse("hi!", locale33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test082");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        boolean boolean4 = petType0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test083");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int15 = petType14.getId();
        java.lang.Integer int16 = petType14.getId();
        java.lang.Integer int17 = petType14.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType14, locale18);
        boolean boolean20 = petType14.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test084");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test085");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setName("hi!");
        petType0.setName("");
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test086");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.toString();
        java.lang.Class<?> wildcardClass5 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test087");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("hi!");
        java.lang.String str5 = petType0.toString();
        java.lang.Integer int6 = petType0.getId();
        java.lang.String str7 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test088");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter22 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int24 = petType23.getId();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter22.print(petType23, locale25);
        org.springframework.samples.petclinic.owner.PetType petType27 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int28 = petType27.getId();
        petType27.setId((java.lang.Integer) 0);
        petType27.setName("");
        java.util.Locale locale33 = null;
        java.lang.String str34 = petTypeFormatter22.print(petType27, locale33);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository35 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter36 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository35);
        org.springframework.samples.petclinic.owner.PetType petType37 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int38 = petType37.getId();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter36.print(petType37, locale39);
        org.springframework.samples.petclinic.owner.PetType petType41 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str42 = petType41.getName();
        boolean boolean43 = petType41.isNew();
        java.lang.Integer int44 = petType41.getId();
        java.lang.String str45 = petType41.toString();
        java.util.Locale locale46 = null;
        java.lang.String str47 = petTypeFormatter36.print(petType41, locale46);
        java.lang.String str48 = petType41.getName();
        petType41.setId((java.lang.Integer) 10);
        java.util.Locale locale51 = null;
        java.lang.String str52 = petTypeFormatter22.print(petType41, locale51);
        boolean boolean53 = petType41.isNew();
        java.util.Locale locale54 = null;
        java.lang.String str55 = petTypeFormatter1.print(petType41, locale54);
        java.util.Locale locale57 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType58 = petTypeFormatter1.parse("hi!", locale57);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNull(int38);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "<null>" + "'", str45, "<null>");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "<null>" + "'", str52, "<null>");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "<null>" + "'", str55, "<null>");
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test089");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 0);
        petType0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test090");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int11 = petType0.getId();
        java.lang.Class<?> wildcardClass12 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test091");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.String str2 = petType0.toString();
        petType0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "<null>" + "'", str2, "<null>");
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test092");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        petType2.setName("hi!");
        petType2.setName("hi!");
        boolean boolean11 = petType2.isNew();
        petType2.setName("");
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test093");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        java.lang.Integer int6 = petType0.getId();
        java.lang.String str7 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test094");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        petType0.setName("hi!");
        petType0.setName("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test095");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        org.springframework.samples.petclinic.owner.PetType petType32 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str33 = petType32.getName();
        boolean boolean34 = petType32.isNew();
        java.lang.Integer int35 = petType32.getId();
        java.lang.String str36 = petType32.toString();
        java.lang.String str37 = petType32.getName();
        boolean boolean38 = petType32.isNew();
        petType32.setId((java.lang.Integer) (-1));
        java.util.Locale locale41 = null;
        java.lang.String str42 = petTypeFormatter1.print(petType32, locale41);
        boolean boolean43 = petType32.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNull(int35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "<null>" + "'", str36, "<null>");
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "<null>" + "'", str42, "<null>");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test096");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository17 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter18 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository17);
        org.springframework.samples.petclinic.owner.PetType petType19 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int20 = petType19.getId();
        java.util.Locale locale21 = null;
        java.lang.String str22 = petTypeFormatter18.print(petType19, locale21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str24 = petType23.getName();
        boolean boolean25 = petType23.isNew();
        java.lang.Integer int26 = petType23.getId();
        java.lang.String str27 = petType23.toString();
        java.lang.String str28 = petType23.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter18.print(petType23, locale29);
        org.springframework.samples.petclinic.owner.PetType petType31 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter18.print(petType31, locale32);
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter1.print(petType31, locale34);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository36 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter37 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository36);
        org.springframework.samples.petclinic.owner.PetType petType38 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int39 = petType38.getId();
        java.util.Locale locale40 = null;
        java.lang.String str41 = petTypeFormatter37.print(petType38, locale40);
        org.springframework.samples.petclinic.owner.PetType petType42 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int43 = petType42.getId();
        petType42.setId((java.lang.Integer) 0);
        java.util.Locale locale46 = null;
        java.lang.String str47 = petTypeFormatter37.print(petType42, locale46);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository48 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter49 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository48);
        org.springframework.samples.petclinic.owner.PetType petType50 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int51 = petType50.getId();
        java.util.Locale locale52 = null;
        java.lang.String str53 = petTypeFormatter49.print(petType50, locale52);
        org.springframework.samples.petclinic.owner.PetType petType54 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str55 = petType54.getName();
        boolean boolean56 = petType54.isNew();
        java.lang.Integer int57 = petType54.getId();
        java.lang.String str58 = petType54.toString();
        java.util.Locale locale59 = null;
        java.lang.String str60 = petTypeFormatter49.print(petType54, locale59);
        java.lang.String str61 = petType54.getName();
        java.util.Locale locale62 = null;
        java.lang.String str63 = petTypeFormatter37.print(petType54, locale62);
        java.util.Locale locale64 = null;
        java.lang.String str65 = petTypeFormatter1.print(petType54, locale64);
        java.util.Locale locale67 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType68 = petTypeFormatter1.parse("", locale67);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "<null>" + "'", str41, "<null>");
        org.junit.Assert.assertNull(int43);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertNull(int51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "<null>" + "'", str53, "<null>");
        org.junit.Assert.assertNull(str55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNull(int57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "<null>" + "'", str58, "<null>");
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "<null>" + "'", str60, "<null>");
        org.junit.Assert.assertNull(str61);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "<null>" + "'", str63, "<null>");
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "<null>" + "'", str65, "<null>");
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test097");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.getName();
        boolean boolean8 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test098");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        java.util.Locale locale3 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType4 = petTypeFormatter1.parse("hi!", locale3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test099");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.Integer int8 = petType2.getId();
        java.lang.Class<?> wildcardClass9 = petType2.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test100");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        petType0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test101");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.Integer int4 = petType0.getId();
        java.lang.String str5 = petType0.getName();
        java.lang.Class<?> wildcardClass6 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test102");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        petType6.setId((java.lang.Integer) 1);
        boolean boolean16 = petType6.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test103");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        java.lang.Integer int9 = petType0.getId();
        java.lang.String str10 = petType0.getName();
        java.lang.Class<?> wildcardClass11 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test104");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setName("hi!");
        java.lang.String str9 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test105");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        petType0.setName("hi!");
        java.lang.Integer int7 = petType0.getId();
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test106");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        java.lang.Integer int14 = petType12.getId();
        boolean boolean15 = petType12.isNew();
        java.util.Locale locale16 = null;
        java.lang.String str17 = petTypeFormatter1.print(petType12, locale16);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test107");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        java.lang.Integer int6 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int9 = petType0.getId();
        boolean boolean10 = petType0.isNew();
        java.lang.String str11 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test108");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test109");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        petType0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test110");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository12 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter13 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int15 = petType14.getId();
        java.util.Locale locale16 = null;
        java.lang.String str17 = petTypeFormatter13.print(petType14, locale16);
        org.springframework.samples.petclinic.owner.PetType petType18 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str19 = petType18.getName();
        boolean boolean20 = petType18.isNew();
        java.lang.Integer int21 = petType18.getId();
        java.lang.String str22 = petType18.toString();
        java.util.Locale locale23 = null;
        java.lang.String str24 = petTypeFormatter13.print(petType18, locale23);
        java.lang.String str25 = petType18.getName();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType18, locale26);
        java.lang.Class<?> wildcardClass28 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test111");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        java.lang.Integer int5 = petType0.getId();
        petType0.setName("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test112");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.String str18 = petType14.toString();
        java.lang.String str19 = petType14.getName();
        boolean boolean20 = petType14.isNew();
        java.lang.String str21 = petType14.getName();
        java.util.Locale locale22 = null;
        java.lang.String str23 = petTypeFormatter1.print(petType14, locale22);
        org.springframework.samples.petclinic.owner.PetType petType24 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str25 = petType24.getName();
        java.lang.Integer int26 = petType24.getId();
        boolean boolean27 = petType24.isNew();
        java.lang.String str28 = petType24.getName();
        boolean boolean29 = petType24.isNew();
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType24, locale30);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "<null>" + "'", str23, "<null>");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test113");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int15 = petType14.getId();
        java.lang.Integer int16 = petType14.getId();
        java.lang.Integer int17 = petType14.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType14, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        java.lang.Integer int22 = petType20.getId();
        petType20.setName("hi!");
        java.lang.String str25 = petType20.toString();
        java.lang.Integer int26 = petType20.getId();
        java.lang.Integer int27 = petType20.getId();
        java.lang.String str28 = petType20.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter1.print(petType20, locale29);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test114");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str3 = petType2.getName();
        java.lang.Integer int4 = petType2.getId();
        boolean boolean5 = petType2.isNew();
        java.lang.String str6 = petType2.toString();
        java.util.Locale locale7 = null;
        java.lang.String str8 = petTypeFormatter1.print(petType2, locale7);
        org.springframework.samples.petclinic.owner.PetType petType9 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str10 = petType9.getName();
        boolean boolean11 = petType9.isNew();
        java.lang.Integer int12 = petType9.getId();
        java.lang.String str13 = petType9.toString();
        java.lang.String str14 = petType9.getName();
        boolean boolean15 = petType9.isNew();
        java.lang.String str16 = petType9.toString();
        boolean boolean17 = petType9.isNew();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType9, locale18);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter21 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository20);
        org.springframework.samples.petclinic.owner.PetType petType22 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int23 = petType22.getId();
        java.util.Locale locale24 = null;
        java.lang.String str25 = petTypeFormatter21.print(petType22, locale24);
        java.lang.String str26 = petType22.getName();
        petType22.setName("hi!");
        petType22.setName("hi!");
        java.lang.String str31 = petType22.toString();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter1.print(petType22, locale32);
        petType22.setName("<null>");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test115");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.Integer int8 = petType0.getId();
        java.lang.String str9 = petType0.getName();
        java.lang.Integer int10 = petType0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test116");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        java.lang.String str20 = petType16.getName();
        petType16.setName("hi!");
        petType16.setName("hi!");
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType16, locale25);
        java.util.Locale locale28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType29 = petTypeFormatter1.parse("hi!", locale28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test117");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        java.lang.Integer int6 = petType0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test118");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        java.lang.Integer int5 = petType0.getId();
        boolean boolean6 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test119");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setName("");
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test120");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.String str18 = petType14.toString();
        java.lang.String str19 = petType14.getName();
        boolean boolean20 = petType14.isNew();
        java.lang.String str21 = petType14.getName();
        java.util.Locale locale22 = null;
        java.lang.String str23 = petTypeFormatter1.print(petType14, locale22);
        java.util.Locale locale25 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType26 = petTypeFormatter1.parse("<null>", locale25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "<null>" + "'", str23, "<null>");
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test121");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.toString();
        boolean boolean8 = petType0.isNew();
        boolean boolean9 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test122");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        petType0.setId((java.lang.Integer) 0);
        java.lang.String str8 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test123");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        boolean boolean3 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test124");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        java.lang.String str20 = petType16.getName();
        petType16.setName("hi!");
        petType16.setName("hi!");
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType16, locale25);
        java.lang.String str27 = petType16.getName();
        java.lang.String str28 = petType16.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test125");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        java.lang.String str9 = petType0.getName();
        java.lang.Integer int10 = petType0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test126");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.lang.String str20 = petType13.getName();
        java.lang.String str21 = petType13.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "<null>" + "'", str21, "<null>");
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test127");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.String str2 = petType0.getName();
        petType0.setId((java.lang.Integer) (-1));
        java.lang.String str5 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test128");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository17 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter18 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository17);
        org.springframework.samples.petclinic.owner.PetType petType19 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int20 = petType19.getId();
        java.util.Locale locale21 = null;
        java.lang.String str22 = petTypeFormatter18.print(petType19, locale21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str24 = petType23.getName();
        boolean boolean25 = petType23.isNew();
        java.lang.Integer int26 = petType23.getId();
        java.lang.String str27 = petType23.toString();
        java.lang.String str28 = petType23.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter18.print(petType23, locale29);
        org.springframework.samples.petclinic.owner.PetType petType31 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter18.print(petType31, locale32);
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter1.print(petType31, locale34);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository36 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter37 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository36);
        org.springframework.samples.petclinic.owner.PetType petType38 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int39 = petType38.getId();
        java.util.Locale locale40 = null;
        java.lang.String str41 = petTypeFormatter37.print(petType38, locale40);
        org.springframework.samples.petclinic.owner.PetType petType42 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int43 = petType42.getId();
        petType42.setId((java.lang.Integer) 0);
        java.util.Locale locale46 = null;
        java.lang.String str47 = petTypeFormatter37.print(petType42, locale46);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository48 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter49 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository48);
        org.springframework.samples.petclinic.owner.PetType petType50 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int51 = petType50.getId();
        java.util.Locale locale52 = null;
        java.lang.String str53 = petTypeFormatter49.print(petType50, locale52);
        org.springframework.samples.petclinic.owner.PetType petType54 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str55 = petType54.getName();
        boolean boolean56 = petType54.isNew();
        java.lang.Integer int57 = petType54.getId();
        java.lang.String str58 = petType54.toString();
        java.util.Locale locale59 = null;
        java.lang.String str60 = petTypeFormatter49.print(petType54, locale59);
        java.lang.String str61 = petType54.getName();
        java.util.Locale locale62 = null;
        java.lang.String str63 = petTypeFormatter37.print(petType54, locale62);
        java.util.Locale locale64 = null;
        java.lang.String str65 = petTypeFormatter1.print(petType54, locale64);
        java.lang.Integer int66 = petType54.getId();
        java.lang.String str67 = petType54.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "<null>" + "'", str41, "<null>");
        org.junit.Assert.assertNull(int43);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertNull(int51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "<null>" + "'", str53, "<null>");
        org.junit.Assert.assertNull(str55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNull(int57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "<null>" + "'", str58, "<null>");
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "<null>" + "'", str60, "<null>");
        org.junit.Assert.assertNull(str61);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "<null>" + "'", str63, "<null>");
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "<null>" + "'", str65, "<null>");
        org.junit.Assert.assertNull(int66);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "<null>" + "'", str67, "<null>");
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test129");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        boolean boolean32 = petType20.isNew();
        petType20.setName("hi!");
        java.lang.String str35 = petType20.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "hi!" + "'", str35, "hi!");
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test130");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("");
        petType0.setName("<null>");
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test131");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 100);
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test132");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.util.Locale locale21 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType22 = petTypeFormatter1.parse("", locale21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test133");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.String str18 = petType14.toString();
        java.lang.String str19 = petType14.getName();
        boolean boolean20 = petType14.isNew();
        java.lang.String str21 = petType14.getName();
        java.util.Locale locale22 = null;
        java.lang.String str23 = petTypeFormatter1.print(petType14, locale22);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository24 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter25 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository24);
        org.springframework.samples.petclinic.owner.PetType petType26 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int27 = petType26.getId();
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter25.print(petType26, locale28);
        org.springframework.samples.petclinic.owner.PetType petType30 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str31 = petType30.getName();
        boolean boolean32 = petType30.isNew();
        java.lang.Integer int33 = petType30.getId();
        java.lang.String str34 = petType30.toString();
        java.lang.String str35 = petType30.getName();
        java.util.Locale locale36 = null;
        java.lang.String str37 = petTypeFormatter25.print(petType30, locale36);
        org.springframework.samples.petclinic.owner.PetType petType38 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter25.print(petType38, locale39);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository41 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter42 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository41);
        org.springframework.samples.petclinic.owner.PetType petType43 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int44 = petType43.getId();
        java.util.Locale locale45 = null;
        java.lang.String str46 = petTypeFormatter42.print(petType43, locale45);
        org.springframework.samples.petclinic.owner.PetType petType47 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str48 = petType47.getName();
        boolean boolean49 = petType47.isNew();
        java.lang.Integer int50 = petType47.getId();
        java.lang.String str51 = petType47.toString();
        java.lang.String str52 = petType47.getName();
        java.util.Locale locale53 = null;
        java.lang.String str54 = petTypeFormatter42.print(petType47, locale53);
        org.springframework.samples.petclinic.owner.PetType petType55 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale56 = null;
        java.lang.String str57 = petTypeFormatter42.print(petType55, locale56);
        java.util.Locale locale58 = null;
        java.lang.String str59 = petTypeFormatter25.print(petType55, locale58);
        java.lang.Integer int60 = petType55.getId();
        java.util.Locale locale61 = null;
        java.lang.String str62 = petTypeFormatter1.print(petType55, locale61);
        org.springframework.samples.petclinic.owner.PetType petType63 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int64 = petType63.getId();
        petType63.setId((java.lang.Integer) 0);
        java.lang.String str67 = petType63.toString();
        java.lang.Integer int68 = petType63.getId();
        java.util.Locale locale69 = null;
        java.lang.String str70 = petTypeFormatter1.print(petType63, locale69);
        org.springframework.samples.petclinic.owner.PetType petType71 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str72 = petType71.toString();
        java.util.Locale locale73 = null;
        java.lang.String str74 = petTypeFormatter1.print(petType71, locale73);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "<null>" + "'", str23, "<null>");
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "<null>" + "'", str29, "<null>");
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "<null>" + "'", str34, "<null>");
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "<null>" + "'", str46, "<null>");
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNull(int50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "<null>" + "'", str51, "<null>");
        org.junit.Assert.assertNull(str52);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "<null>" + "'", str54, "<null>");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "<null>" + "'", str57, "<null>");
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "<null>" + "'", str59, "<null>");
        org.junit.Assert.assertNull(int60);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "<null>" + "'", str62, "<null>");
        org.junit.Assert.assertNull(int64);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "<null>" + "'", str67, "<null>");
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "<null>" + "'", str70, "<null>");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "<null>" + "'", str72, "<null>");
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "<null>" + "'", str74, "<null>");
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test134");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("hi!");
        petType0.setName("");
        java.lang.String str7 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test135");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 0);
        petType0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test136");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        java.util.Locale locale22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType23 = petTypeFormatter1.parse("<null>", locale22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test137");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter15.print(petType20, locale25);
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 10);
        java.util.Locale locale30 = null;
        java.lang.String str31 = petTypeFormatter1.print(petType20, locale30);
        org.springframework.samples.petclinic.owner.PetType petType32 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str33 = petType32.getName();
        boolean boolean34 = petType32.isNew();
        java.lang.Integer int35 = petType32.getId();
        java.lang.Integer int36 = petType32.getId();
        java.lang.Integer int37 = petType32.getId();
        java.lang.Integer int38 = petType32.getId();
        boolean boolean39 = petType32.isNew();
        java.lang.Integer int40 = petType32.getId();
        java.util.Locale locale41 = null;
        java.lang.String str42 = petTypeFormatter1.print(petType32, locale41);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "<null>" + "'", str26, "<null>");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "<null>" + "'", str31, "<null>");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNull(int35);
        org.junit.Assert.assertNull(int36);
        org.junit.Assert.assertNull(int37);
        org.junit.Assert.assertNull(int38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNull(int40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "<null>" + "'", str42, "<null>");
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test138");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        petType14.setName("");
        java.lang.Class<?> wildcardClass19 = petType14.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test139");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.lang.String str20 = petType13.getName();
        java.lang.Integer int21 = petType13.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test140");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.String str8 = petType2.toString();
        java.lang.String str9 = petType2.getName();
        java.lang.String str10 = petType2.toString();
        java.lang.Integer int11 = petType2.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test141");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        petType6.setId((java.lang.Integer) 1);
        java.lang.Integer int16 = petType6.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test142");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int7 = petType0.getId();
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test143");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("hi!");
        java.lang.String str5 = petType0.toString();
        java.lang.Integer int6 = petType0.getId();
        java.lang.Integer int7 = petType0.getId();
        java.lang.String str8 = petType0.getName();
        java.lang.String str9 = petType0.getName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test144");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.String str4 = petType0.toString();
        petType0.setName("");
        java.lang.Class<?> wildcardClass7 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test145");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.toString();
        java.lang.String str8 = petType2.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test146");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test147");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        java.util.Locale locale29 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType30 = petTypeFormatter1.parse("hi!", locale29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test148");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.Integer int8 = petType0.getId();
        petType0.setName("<null>");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test149");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.Integer int18 = petType14.getId();
        petType14.setId((java.lang.Integer) 10);
        java.lang.Integer int21 = petType14.getId();
        java.lang.Integer int22 = petType14.getId();
        java.util.Locale locale23 = null;
        java.lang.String str24 = petTypeFormatter1.print(petType14, locale23);
        org.springframework.samples.petclinic.owner.PetType petType25 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int26 = petType25.getId();
        java.lang.Integer int27 = petType25.getId();
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType25, locale28);
        org.springframework.samples.petclinic.owner.PetType petType30 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str31 = petType30.getName();
        java.lang.Integer int32 = petType30.getId();
        boolean boolean33 = petType30.isNew();
        petType30.setName("");
        petType30.setName("");
        java.lang.String str38 = petType30.toString();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter1.print(petType30, locale39);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "<null>" + "'", str29, "<null>");
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test150");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.getName();
        boolean boolean6 = petType0.isNew();
        java.lang.String str7 = petType0.getName();
        petType0.setId((java.lang.Integer) 100);
        java.lang.Integer int10 = petType0.getId();
        java.lang.String str11 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test151");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        petType0.setId((java.lang.Integer) 0);
        petType0.setId((java.lang.Integer) 0);
        java.lang.Class<?> wildcardClass10 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test152");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str3 = petType2.getName();
        java.lang.Integer int4 = petType2.getId();
        boolean boolean5 = petType2.isNew();
        java.lang.String str6 = petType2.toString();
        java.util.Locale locale7 = null;
        java.lang.String str8 = petTypeFormatter1.print(petType2, locale7);
        org.springframework.samples.petclinic.owner.PetType petType9 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str10 = petType9.getName();
        java.lang.Integer int11 = petType9.getId();
        petType9.setName("hi!");
        petType9.setId((java.lang.Integer) 10);
        java.util.Locale locale16 = null;
        java.lang.String str17 = petTypeFormatter1.print(petType9, locale16);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test153");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str3 = petType2.getName();
        java.lang.Integer int4 = petType2.getId();
        boolean boolean5 = petType2.isNew();
        java.lang.String str6 = petType2.toString();
        java.util.Locale locale7 = null;
        java.lang.String str8 = petTypeFormatter1.print(petType2, locale7);
        org.springframework.samples.petclinic.owner.PetType petType9 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str10 = petType9.getName();
        boolean boolean11 = petType9.isNew();
        java.lang.Integer int12 = petType9.getId();
        java.lang.String str13 = petType9.toString();
        java.lang.String str14 = petType9.getName();
        boolean boolean15 = petType9.isNew();
        java.lang.String str16 = petType9.toString();
        boolean boolean17 = petType9.isNew();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType9, locale18);
        org.springframework.samples.petclinic.owner.PetType petType20 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str21 = petType20.getName();
        boolean boolean22 = petType20.isNew();
        java.lang.Integer int23 = petType20.getId();
        java.lang.String str24 = petType20.toString();
        java.lang.String str25 = petType20.getName();
        boolean boolean26 = petType20.isNew();
        java.lang.String str27 = petType20.getName();
        petType20.setId((java.lang.Integer) 100);
        java.lang.Integer int30 = petType20.getId();
        java.util.Locale locale31 = null;
        java.lang.String str32 = petTypeFormatter1.print(petType20, locale31);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 100 + "'", int30 == 100);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "<null>" + "'", str32, "<null>");
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test154");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        petType0.setId((java.lang.Integer) 0);
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test155");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.getName();
        java.lang.Integer int5 = petType0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test156");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.String str2 = petType0.getName();
        petType0.setName("");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test157");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        org.springframework.samples.petclinic.owner.PetType petType30 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str31 = petType30.getName();
        boolean boolean32 = petType30.isNew();
        java.lang.Integer int33 = petType30.getId();
        java.lang.String str34 = petType30.toString();
        java.lang.String str35 = petType30.getName();
        boolean boolean36 = petType30.isNew();
        java.lang.String str37 = petType30.toString();
        petType30.setId((java.lang.Integer) 1);
        java.lang.String str40 = petType30.toString();
        java.util.Locale locale41 = null;
        java.lang.String str42 = petTypeFormatter1.print(petType30, locale41);
        boolean boolean43 = petType30.isNew();
        java.lang.Class<?> wildcardClass44 = petType30.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "<null>" + "'", str34, "<null>");
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "<null>" + "'", str42, "<null>");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(wildcardClass44);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test158");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        java.lang.Integer int6 = petType0.getId();
        boolean boolean7 = petType0.isNew();
        java.lang.Integer int8 = petType0.getId();
        java.lang.Class<?> wildcardClass9 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test159");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter1.print(petType6, locale10);
        petType6.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test160");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        java.lang.Integer int9 = petType0.getId();
        java.lang.String str10 = petType0.getName();
        java.lang.String str11 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test161");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        petType21.setId((java.lang.Integer) 10);
        boolean boolean30 = petType21.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test162");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int7 = petType6.getId();
        petType6.setId((java.lang.Integer) 0);
        petType6.setName("");
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        boolean boolean16 = petType14.isNew();
        java.lang.Integer int17 = petType14.getId();
        java.lang.Integer int18 = petType14.getId();
        petType14.setId((java.lang.Integer) 10);
        java.lang.Integer int21 = petType14.getId();
        java.lang.Integer int22 = petType14.getId();
        java.util.Locale locale23 = null;
        java.lang.String str24 = petTypeFormatter1.print(petType14, locale23);
        org.springframework.samples.petclinic.owner.PetType petType25 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int26 = petType25.getId();
        java.lang.Integer int27 = petType25.getId();
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType25, locale28);
        java.lang.String str30 = petType25.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "<null>" + "'", str24, "<null>");
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "<null>" + "'", str29, "<null>");
        org.junit.Assert.assertNull(str30);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test163");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str3 = petType2.getName();
        java.lang.Integer int4 = petType2.getId();
        boolean boolean5 = petType2.isNew();
        java.lang.String str6 = petType2.toString();
        java.util.Locale locale7 = null;
        java.lang.String str8 = petTypeFormatter1.print(petType2, locale7);
        java.util.Locale locale10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType11 = petTypeFormatter1.parse("", locale10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test164");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        petType0.setId((java.lang.Integer) 10);
        java.lang.Integer int7 = petType0.getId();
        java.lang.Integer int8 = petType0.getId();
        petType0.setName("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test165");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        petType0.setName("hi!");
        petType0.setId((java.lang.Integer) 10);
        java.lang.String str7 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test166");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str3 = petType2.getName();
        java.lang.Integer int4 = petType2.getId();
        boolean boolean5 = petType2.isNew();
        java.lang.String str6 = petType2.toString();
        java.util.Locale locale7 = null;
        java.lang.String str8 = petTypeFormatter1.print(petType2, locale7);
        org.springframework.samples.petclinic.owner.PetType petType9 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str10 = petType9.getName();
        boolean boolean11 = petType9.isNew();
        java.lang.Integer int12 = petType9.getId();
        java.lang.String str13 = petType9.toString();
        java.lang.String str14 = petType9.getName();
        boolean boolean15 = petType9.isNew();
        java.lang.String str16 = petType9.toString();
        boolean boolean17 = petType9.isNew();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType9, locale18);
        java.util.Locale locale21 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType22 = petTypeFormatter1.parse("", locale21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test167");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale15 = null;
        java.lang.String str16 = petTypeFormatter1.print(petType14, locale15);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository17 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter18 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository17);
        org.springframework.samples.petclinic.owner.PetType petType19 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int20 = petType19.getId();
        java.util.Locale locale21 = null;
        java.lang.String str22 = petTypeFormatter18.print(petType19, locale21);
        org.springframework.samples.petclinic.owner.PetType petType23 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str24 = petType23.getName();
        boolean boolean25 = petType23.isNew();
        java.lang.Integer int26 = petType23.getId();
        java.lang.String str27 = petType23.toString();
        java.lang.String str28 = petType23.getName();
        java.util.Locale locale29 = null;
        java.lang.String str30 = petTypeFormatter18.print(petType23, locale29);
        org.springframework.samples.petclinic.owner.PetType petType31 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale32 = null;
        java.lang.String str33 = petTypeFormatter18.print(petType31, locale32);
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter1.print(petType31, locale34);
        boolean boolean36 = petType31.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "<null>" + "'", str22, "<null>");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test168");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        petType2.setName("hi!");
        java.lang.String str9 = petType2.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test169");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.Integer int8 = petType2.getId();
        petType2.setName("");
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test170");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.getName();
        petType0.setName("hi!");
        java.lang.String str7 = petType0.getName();
        java.lang.String str8 = petType0.getName();
        java.lang.Integer int9 = petType0.getId();
        java.lang.Class<?> wildcardClass10 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test171");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository30 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter31 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository30);
        org.springframework.samples.petclinic.owner.PetType petType32 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int33 = petType32.getId();
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter31.print(petType32, locale34);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository36 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter37 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository36);
        org.springframework.samples.petclinic.owner.PetType petType38 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int39 = petType38.getId();
        java.util.Locale locale40 = null;
        java.lang.String str41 = petTypeFormatter37.print(petType38, locale40);
        org.springframework.samples.petclinic.owner.PetType petType42 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str43 = petType42.getName();
        boolean boolean44 = petType42.isNew();
        java.lang.Integer int45 = petType42.getId();
        java.lang.String str46 = petType42.toString();
        java.util.Locale locale47 = null;
        java.lang.String str48 = petTypeFormatter37.print(petType42, locale47);
        java.util.Locale locale49 = null;
        java.lang.String str50 = petTypeFormatter31.print(petType42, locale49);
        org.springframework.samples.petclinic.owner.PetType petType51 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str52 = petType51.getName();
        boolean boolean53 = petType51.isNew();
        java.lang.Integer int54 = petType51.getId();
        java.lang.Integer int55 = petType51.getId();
        petType51.setName("hi!");
        java.util.Locale locale58 = null;
        java.lang.String str59 = petTypeFormatter31.print(petType51, locale58);
        java.lang.Integer int60 = petType51.getId();
        petType51.setName("<null>");
        java.util.Locale locale63 = null;
        java.lang.String str64 = petTypeFormatter1.print(petType51, locale63);
        java.util.Locale locale66 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType67 = petTypeFormatter1.parse("<null>", locale66);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "<null>" + "'", str41, "<null>");
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNull(int45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "<null>" + "'", str46, "<null>");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "<null>" + "'", str48, "<null>");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "<null>" + "'", str50, "<null>");
        org.junit.Assert.assertNull(str52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNull(int54);
        org.junit.Assert.assertNull(int55);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "hi!" + "'", str59, "hi!");
        org.junit.Assert.assertNull(int60);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "<null>" + "'", str64, "<null>");
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test172");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        java.lang.String str20 = petType16.getName();
        petType16.setName("hi!");
        petType16.setName("hi!");
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType16, locale25);
        java.lang.String str27 = petType16.getName();
        java.lang.Integer int28 = petType16.getId();
        boolean boolean29 = petType16.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test173");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setName("");
        petType0.setName("");
        java.lang.String str8 = petType0.toString();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int11 = petType0.getId();
        java.lang.String str12 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test174");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        petType21.setId((java.lang.Integer) 10);
        java.lang.Integer int30 = petType21.getId();
        java.lang.Integer int31 = petType21.getId();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 10 + "'", int30 == 10);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 10 + "'", int31 == 10);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test175");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        java.lang.Integer int16 = petType14.getId();
        boolean boolean17 = petType14.isNew();
        petType14.setName("");
        petType14.setName("");
        java.lang.String str22 = petType14.toString();
        java.lang.Integer int23 = petType14.getId();
        java.lang.String str24 = petType14.getName();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType14, locale25);
        java.lang.Class<?> wildcardClass27 = petType14.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(wildcardClass27);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test176");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        petType6.setName("<null>");
        java.lang.String str16 = petType6.toString();
        java.lang.Class<?> wildcardClass17 = petType6.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test177");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.toString();
        boolean boolean5 = petType0.isNew();
        java.lang.String str6 = petType0.toString();
        petType0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test178");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        org.springframework.samples.petclinic.owner.PetType petType30 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str31 = petType30.getName();
        boolean boolean32 = petType30.isNew();
        java.lang.Integer int33 = petType30.getId();
        java.lang.String str34 = petType30.toString();
        java.lang.String str35 = petType30.getName();
        boolean boolean36 = petType30.isNew();
        java.lang.String str37 = petType30.toString();
        petType30.setId((java.lang.Integer) 1);
        java.lang.String str40 = petType30.toString();
        java.util.Locale locale41 = null;
        java.lang.String str42 = petTypeFormatter1.print(petType30, locale41);
        org.springframework.samples.petclinic.owner.PetType petType43 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str44 = petType43.getName();
        java.lang.Integer int45 = petType43.getId();
        java.lang.Integer int46 = petType43.getId();
        java.lang.String str47 = petType43.toString();
        boolean boolean48 = petType43.isNew();
        java.util.Locale locale49 = null;
        java.lang.String str50 = petTypeFormatter1.print(petType43, locale49);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "<null>" + "'", str34, "<null>");
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "<null>" + "'", str42, "<null>");
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertNull(int45);
        org.junit.Assert.assertNull(int46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "<null>" + "'", str47, "<null>");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "<null>" + "'", str50, "<null>");
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test179");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        java.lang.Integer int5 = petType0.getId();
        java.lang.String str6 = petType0.getName();
        boolean boolean7 = petType0.isNew();
        boolean boolean8 = petType0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test180");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        java.lang.Integer int3 = petType0.getId();
        boolean boolean4 = petType0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test181");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        java.lang.String str30 = petType21.getName();
        petType21.setName("<null>");
        java.lang.String str33 = petType21.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "<null>" + "'", str33, "<null>");
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test182");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter15 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository14);
        org.springframework.samples.petclinic.owner.PetType petType16 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int17 = petType16.getId();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter15.print(petType16, locale18);
        java.lang.String str20 = petType16.getName();
        petType16.setName("hi!");
        petType16.setName("hi!");
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType16, locale25);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository27 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter28 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository27);
        org.springframework.samples.petclinic.owner.PetType petType29 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int30 = petType29.getId();
        java.util.Locale locale31 = null;
        java.lang.String str32 = petTypeFormatter28.print(petType29, locale31);
        org.springframework.samples.petclinic.owner.PetType petType33 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str34 = petType33.getName();
        boolean boolean35 = petType33.isNew();
        java.lang.Integer int36 = petType33.getId();
        java.lang.String str37 = petType33.toString();
        java.lang.String str38 = petType33.getName();
        java.util.Locale locale39 = null;
        java.lang.String str40 = petTypeFormatter28.print(petType33, locale39);
        org.springframework.samples.petclinic.owner.PetType petType41 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str42 = petType41.getName();
        boolean boolean43 = petType41.isNew();
        java.lang.Integer int44 = petType41.getId();
        java.lang.String str45 = petType41.toString();
        java.lang.String str46 = petType41.getName();
        boolean boolean47 = petType41.isNew();
        java.lang.String str48 = petType41.getName();
        java.util.Locale locale49 = null;
        java.lang.String str50 = petTypeFormatter28.print(petType41, locale49);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository51 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter52 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository51);
        org.springframework.samples.petclinic.owner.PetType petType53 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int54 = petType53.getId();
        java.util.Locale locale55 = null;
        java.lang.String str56 = petTypeFormatter52.print(petType53, locale55);
        org.springframework.samples.petclinic.owner.PetType petType57 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str58 = petType57.getName();
        boolean boolean59 = petType57.isNew();
        java.lang.Integer int60 = petType57.getId();
        java.lang.String str61 = petType57.toString();
        java.lang.String str62 = petType57.getName();
        java.util.Locale locale63 = null;
        java.lang.String str64 = petTypeFormatter52.print(petType57, locale63);
        org.springframework.samples.petclinic.owner.PetType petType65 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale66 = null;
        java.lang.String str67 = petTypeFormatter52.print(petType65, locale66);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository68 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter69 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository68);
        org.springframework.samples.petclinic.owner.PetType petType70 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int71 = petType70.getId();
        java.util.Locale locale72 = null;
        java.lang.String str73 = petTypeFormatter69.print(petType70, locale72);
        org.springframework.samples.petclinic.owner.PetType petType74 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str75 = petType74.getName();
        boolean boolean76 = petType74.isNew();
        java.lang.Integer int77 = petType74.getId();
        java.lang.String str78 = petType74.toString();
        java.lang.String str79 = petType74.getName();
        java.util.Locale locale80 = null;
        java.lang.String str81 = petTypeFormatter69.print(petType74, locale80);
        org.springframework.samples.petclinic.owner.PetType petType82 = new org.springframework.samples.petclinic.owner.PetType();
        java.util.Locale locale83 = null;
        java.lang.String str84 = petTypeFormatter69.print(petType82, locale83);
        java.util.Locale locale85 = null;
        java.lang.String str86 = petTypeFormatter52.print(petType82, locale85);
        java.lang.Integer int87 = petType82.getId();
        java.util.Locale locale88 = null;
        java.lang.String str89 = petTypeFormatter28.print(petType82, locale88);
        org.springframework.samples.petclinic.owner.PetType petType90 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int91 = petType90.getId();
        petType90.setId((java.lang.Integer) 0);
        java.lang.String str94 = petType90.toString();
        java.lang.Integer int95 = petType90.getId();
        java.util.Locale locale96 = null;
        java.lang.String str97 = petTypeFormatter28.print(petType90, locale96);
        java.util.Locale locale98 = null;
        java.lang.String str99 = petTypeFormatter1.print(petType90, locale98);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNull(int30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "<null>" + "'", str32, "<null>");
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNull(int36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "<null>" + "'", str40, "<null>");
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "<null>" + "'", str45, "<null>");
        org.junit.Assert.assertNull(str46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "<null>" + "'", str50, "<null>");
        org.junit.Assert.assertNull(int54);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "<null>" + "'", str56, "<null>");
        org.junit.Assert.assertNull(str58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNull(int60);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "<null>" + "'", str61, "<null>");
        org.junit.Assert.assertNull(str62);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "<null>" + "'", str64, "<null>");
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "<null>" + "'", str67, "<null>");
        org.junit.Assert.assertNull(int71);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "<null>" + "'", str73, "<null>");
        org.junit.Assert.assertNull(str75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertNull(int77);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "<null>" + "'", str78, "<null>");
        org.junit.Assert.assertNull(str79);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "<null>" + "'", str81, "<null>");
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "<null>" + "'", str84, "<null>");
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "<null>" + "'", str86, "<null>");
        org.junit.Assert.assertNull(int87);
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "<null>" + "'", str89, "<null>");
        org.junit.Assert.assertNull(int91);
        org.junit.Assert.assertEquals("'" + str94 + "' != '" + "<null>" + "'", str94, "<null>");
        org.junit.Assert.assertTrue("'" + int95 + "' != '" + 0 + "'", int95 == 0);
        org.junit.Assert.assertEquals("'" + str97 + "' != '" + "<null>" + "'", str97, "<null>");
        org.junit.Assert.assertEquals("'" + str99 + "' != '" + "<null>" + "'", str99, "<null>");
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test183");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setId((java.lang.Integer) 10);
        petType0.setName("hi!");
        java.lang.String str9 = petType0.getName();
        java.lang.String str10 = petType0.getName();
        java.lang.String str11 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test184");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.util.Locale locale11 = null;
        java.lang.String str12 = petTypeFormatter1.print(petType6, locale11);
        org.springframework.samples.petclinic.owner.PetType petType13 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int14 = petType13.getId();
        petType13.setId((java.lang.Integer) 0);
        java.lang.String str17 = petType13.toString();
        java.util.Locale locale18 = null;
        java.lang.String str19 = petTypeFormatter1.print(petType13, locale18);
        java.lang.String str20 = petType13.toString();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test185");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        petType2.setName("hi!");
        petType2.setName("hi!");
        java.lang.String str11 = petType2.toString();
        java.lang.String str12 = petType2.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test186");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        java.lang.Integer int2 = petType0.getId();
        java.lang.String str3 = petType0.getName();
        java.lang.String str4 = petType0.toString();
        java.lang.Integer int5 = petType0.getId();
        java.lang.String str6 = petType0.getName();
        boolean boolean7 = petType0.isNew();
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test187");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.String str25 = petType21.toString();
        java.util.Locale locale26 = null;
        java.lang.String str27 = petTypeFormatter1.print(petType21, locale26);
        petType21.setId((java.lang.Integer) 10);
        java.lang.String str30 = petType21.toString();
        java.lang.String str31 = petType21.getName();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "<null>" + "'", str27, "<null>");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "<null>" + "'", str30, "<null>");
        org.junit.Assert.assertNull(str31);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test188");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetType petType6 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str7 = petType6.getName();
        boolean boolean8 = petType6.isNew();
        java.lang.Integer int9 = petType6.getId();
        java.lang.String str10 = petType6.toString();
        java.lang.String str11 = petType6.getName();
        java.util.Locale locale12 = null;
        java.lang.String str13 = petTypeFormatter1.print(petType6, locale12);
        org.springframework.samples.petclinic.owner.PetType petType14 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str15 = petType14.getName();
        java.lang.Integer int16 = petType14.getId();
        boolean boolean17 = petType14.isNew();
        petType14.setName("");
        petType14.setName("");
        java.lang.String str22 = petType14.toString();
        java.lang.Integer int23 = petType14.getId();
        java.lang.String str24 = petType14.getName();
        java.util.Locale locale25 = null;
        java.lang.String str26 = petTypeFormatter1.print(petType14, locale25);
        java.lang.Class<?> wildcardClass27 = petTypeFormatter1.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "<null>" + "'", str10, "<null>");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(wildcardClass27);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test189");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        petType0.setName("hi!");
        boolean boolean7 = petType0.isNew();
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test190");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str1 = petType0.getName();
        boolean boolean2 = petType0.isNew();
        java.lang.Integer int3 = petType0.getId();
        java.lang.Integer int4 = petType0.getId();
        java.lang.Integer int5 = petType0.getId();
        java.lang.Integer int6 = petType0.getId();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int9 = petType0.getId();
        boolean boolean10 = petType0.isNew();
        boolean boolean11 = petType0.isNew();
        java.lang.String str12 = petType0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test191");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter7 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository6);
        org.springframework.samples.petclinic.owner.PetType petType8 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int9 = petType8.getId();
        java.util.Locale locale10 = null;
        java.lang.String str11 = petTypeFormatter7.print(petType8, locale10);
        org.springframework.samples.petclinic.owner.PetType petType12 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str13 = petType12.getName();
        boolean boolean14 = petType12.isNew();
        java.lang.Integer int15 = petType12.getId();
        java.lang.String str16 = petType12.toString();
        java.util.Locale locale17 = null;
        java.lang.String str18 = petTypeFormatter7.print(petType12, locale17);
        java.util.Locale locale19 = null;
        java.lang.String str20 = petTypeFormatter1.print(petType12, locale19);
        org.springframework.samples.petclinic.owner.PetType petType21 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str22 = petType21.getName();
        boolean boolean23 = petType21.isNew();
        java.lang.Integer int24 = petType21.getId();
        java.lang.Integer int25 = petType21.getId();
        petType21.setName("hi!");
        java.util.Locale locale28 = null;
        java.lang.String str29 = petTypeFormatter1.print(petType21, locale28);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository30 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter31 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository30);
        org.springframework.samples.petclinic.owner.PetType petType32 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int33 = petType32.getId();
        java.util.Locale locale34 = null;
        java.lang.String str35 = petTypeFormatter31.print(petType32, locale34);
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository36 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter37 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository36);
        org.springframework.samples.petclinic.owner.PetType petType38 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int39 = petType38.getId();
        java.util.Locale locale40 = null;
        java.lang.String str41 = petTypeFormatter37.print(petType38, locale40);
        org.springframework.samples.petclinic.owner.PetType petType42 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str43 = petType42.getName();
        boolean boolean44 = petType42.isNew();
        java.lang.Integer int45 = petType42.getId();
        java.lang.String str46 = petType42.toString();
        java.util.Locale locale47 = null;
        java.lang.String str48 = petTypeFormatter37.print(petType42, locale47);
        java.util.Locale locale49 = null;
        java.lang.String str50 = petTypeFormatter31.print(petType42, locale49);
        org.springframework.samples.petclinic.owner.PetType petType51 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.String str52 = petType51.getName();
        boolean boolean53 = petType51.isNew();
        java.lang.Integer int54 = petType51.getId();
        java.lang.Integer int55 = petType51.getId();
        petType51.setName("hi!");
        java.util.Locale locale58 = null;
        java.lang.String str59 = petTypeFormatter31.print(petType51, locale58);
        java.lang.Integer int60 = petType51.getId();
        petType51.setName("<null>");
        java.util.Locale locale63 = null;
        java.lang.String str64 = petTypeFormatter1.print(petType51, locale63);
        java.util.Locale locale66 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.PetType petType67 = petTypeFormatter1.parse("", locale66);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "<null>" + "'", str18, "<null>");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "<null>" + "'", str35, "<null>");
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "<null>" + "'", str41, "<null>");
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNull(int45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "<null>" + "'", str46, "<null>");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "<null>" + "'", str48, "<null>");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "<null>" + "'", str50, "<null>");
        org.junit.Assert.assertNull(str52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNull(int54);
        org.junit.Assert.assertNull(int55);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "hi!" + "'", str59, "hi!");
        org.junit.Assert.assertNull(int60);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "<null>" + "'", str64, "<null>");
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test192");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        petType2.setName("");
        java.lang.Class<?> wildcardClass10 = petType2.getClass();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test193");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        petType2.setName("");
        java.lang.String str10 = petType2.toString();
        petType2.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test194");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        petType0.setId((java.lang.Integer) 0);
        java.lang.Integer int6 = petType0.getId();
        boolean boolean7 = petType0.isNew();
        java.lang.Class<?> wildcardClass8 = petType0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test195");
        org.springframework.samples.petclinic.owner.PetType petType0 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int1 = petType0.getId();
        java.lang.Integer int2 = petType0.getId();
        boolean boolean3 = petType0.isNew();
        java.lang.String str4 = petType0.toString();
        java.lang.String str5 = petType0.toString();
        petType0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetTypeFormatterRandoopTest0.test196");
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeFormatter petTypeFormatter1 = new org.springframework.samples.petclinic.owner.PetTypeFormatter(petTypeRepository0);
        org.springframework.samples.petclinic.owner.PetType petType2 = new org.springframework.samples.petclinic.owner.PetType();
        java.lang.Integer int3 = petType2.getId();
        java.util.Locale locale4 = null;
        java.lang.String str5 = petTypeFormatter1.print(petType2, locale4);
        java.lang.String str6 = petType2.getName();
        java.lang.String str7 = petType2.getName();
        java.lang.String str8 = petType2.toString();
        java.lang.String str9 = petType2.getName();
        boolean boolean10 = petType2.isNew();
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "<null>" + "'", str8, "<null>");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }
}

