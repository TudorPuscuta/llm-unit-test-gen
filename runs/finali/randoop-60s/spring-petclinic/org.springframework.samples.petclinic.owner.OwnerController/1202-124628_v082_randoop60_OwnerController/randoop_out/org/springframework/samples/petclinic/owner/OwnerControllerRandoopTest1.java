package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OwnerControllerRandoopTest1 {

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
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test501");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        boolean boolean6 = owner0.isNew();
        owner0.setFirstName("hi!");
        java.lang.String str9 = owner0.getTelephone();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test502");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        java.lang.String str7 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test503");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test504");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getFirstName();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getCity();
        owner0.setCity("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test505");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        owner0.setTelephone("owners/findOwners");
        boolean boolean14 = owner0.isNew();
        owner0.setFirstName("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test506");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners");
        java.lang.Integer int15 = owner0.getId();
        java.lang.String str16 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet("hi!", false);
        java.lang.String str20 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet23 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNull(pet23);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test507");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test508");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/findOwners");
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test509");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test510");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        java.lang.String str12 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "owners/findOwners" + "'", str12, "owners/findOwners");
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test511");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test512");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner5.toString();
        java.lang.String str11 = owner5.getTelephone();
        java.lang.Integer int12 = owner5.getId();
        java.lang.String str13 = owner5.getTelephone();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processUpdateOwnerForm(owner5, bindingResult14, 10, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test513");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test514");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        java.lang.String str4 = owner0.getCity();
        owner0.setCity("owners/findOwners");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test515");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        boolean boolean13 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test516");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.toString();
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test517");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner5.getPets();
        java.lang.String str12 = owner5.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner5.getPets();
        org.springframework.samples.petclinic.owner.Pet pet15 = owner5.getPet("hi!");
        java.lang.String str16 = owner5.getLastName();
        owner5.setLastName("");
        java.lang.String str19 = owner5.getFirstName();
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processCreationForm(owner5, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test518");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        java.lang.String str3 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("", false);
        owner0.setAddress("");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test519");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test520");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test521");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str11 = owner0.getTelephone();
        owner0.setTelephone("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test522");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        owner0.setCity("hi!");
        java.lang.String str12 = owner0.getAddress();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test523");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner5.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner5.getPet((java.lang.Integer) 1);
        java.lang.String str13 = owner5.getLastName();
        java.lang.String str14 = owner5.getTelephone();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processCreationForm(owner5, bindingResult15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test524");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("owners/findOwners", false);
        boolean boolean11 = owner0.isNew();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test525");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        java.lang.String str3 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test526");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test527");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setId((java.lang.Integer) (-1));
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("hi!", true);
        owner0.setFirstName("owners/findOwners");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test528");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getAddress();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test529");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        owner0.setAddress("hi!");
        java.lang.Class<?> wildcardClass15 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test530");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("");
        owner0.setAddress("hi!");
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test531");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test532");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        boolean boolean6 = owner0.isNew();
        java.lang.String str7 = owner0.getCity();
        java.lang.String str8 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", false);
        owner0.setCity("owners/findOwners");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test533");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test534");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.String str11 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        boolean boolean13 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test535");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        java.lang.String str6 = owner3.getAddress();
        java.lang.String str7 = owner3.toString();
        org.springframework.validation.BindingResult bindingResult8 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = ownerController1.processUpdateOwnerForm(owner3, bindingResult8, (int) '#', redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test536");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!");
        java.lang.String str12 = owner0.getLastName();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        java.lang.String str15 = owner0.getLastName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test537");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setId((java.lang.Integer) 0);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getLastName();
        owner0.setCity("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test538");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/findOwners");
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test539");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.toString();
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test540");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners");
        org.springframework.samples.petclinic.owner.Visit visit15 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test541");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test542");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test543");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        owner0.setCity("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test544");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        boolean boolean9 = owner0.isNew();
        boolean boolean10 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test545");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getCity();
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getLastName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test546");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getFirstName();
        owner0.setTelephone("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/findOwners");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test547");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setId((java.lang.Integer) 100);
        java.lang.Integer int11 = owner0.getId();
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test548");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        java.lang.String str14 = owner7.getFirstName();
        java.lang.String str15 = owner7.getLastName();
        boolean boolean16 = owner7.isNew();
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processUpdateOwnerForm(owner7, bindingResult17, (int) ' ', redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test549");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test550");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView10 = ownerController1.showOwner(100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test551");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setLastName("owners/findOwners");
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test552");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test553");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet16 = owner8.getPet("", false);
        owner8.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str19 = owner8.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet22 = owner8.getPet("owners/findOwners", true);
        java.lang.String str23 = owner8.getFirstName();
        owner8.setLastName("hi!");
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes28 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = ownerController1.processUpdateOwnerForm(owner8, bindingResult26, (int) (short) 100, redirectAttributes28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(pet22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str23, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test554");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test555");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test556");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setId((java.lang.Integer) (-1));
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("hi!", true);
        java.lang.String str15 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test557");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.Integer int11 = owner0.getId();
        java.lang.String str12 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test558");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test559");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        boolean boolean11 = owner0.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(petList12);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test560");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str13 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test561");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners");
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test562");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 10);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test563");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("hi!", false);
        owner8.setCity("");
        java.lang.String str16 = owner8.getFirstName();
        java.lang.String str17 = owner8.getCity();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner8.getPet((java.lang.Integer) 0);
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = ownerController1.processUpdateOwnerForm(owner8, bindingResult20, 100, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test564");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = null;
        owner0.addPet(pet13);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test565");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test566");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        boolean boolean8 = owner0.isNew();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners", false);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test567");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner5.getPets();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner5.getPet("", true);
        java.lang.String str15 = owner5.getLastName();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processUpdateOwnerForm(owner5, bindingResult16, 0, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test568");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str10 = owner0.getAddress();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test569");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test570");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test571");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test572");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setId((java.lang.Integer) 0);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getLastName();
        owner0.setCity("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test573");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        java.lang.String str10 = ownerController1.initUpdateOwnerForm();
        java.lang.String str11 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str10, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str11, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test574");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        owner0.setTelephone("");
        owner0.setCity("hi!");
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test575");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        java.lang.String str9 = ownerController1.initFindForm();
        java.lang.String str10 = ownerController1.initUpdateOwnerForm();
        java.lang.String str11 = ownerController1.initUpdateOwnerForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str10, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str11, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test576");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        owner0.setCity("hi!");
        java.lang.String str14 = owner0.getTelephone();
        boolean boolean15 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test577");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test578");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner9 = ownerController1.findOwner((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test579");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        boolean boolean11 = owner0.isNew();
        owner0.setTelephone("hi!");
        owner0.setFirstName("owners/findOwners");
        java.lang.String str16 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test580");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        owner0.setId((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/findOwners");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = pet11.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test581");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        java.lang.String str12 = owner0.getCity();
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setCity("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test582");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        java.lang.String str9 = ownerController1.initFindForm();
        java.lang.String str10 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/findOwners" + "'", str10, "owners/findOwners");
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test583");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test584");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setFirstName("");
        owner0.setFirstName("");
        java.lang.String str13 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("owners/findOwners", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test585");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("owners/createOrUpdateOwnerForm");
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test586");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        boolean boolean8 = owner0.isNew();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test587");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/findOwners" + "'", str8, "owners/findOwners");
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test588");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test589");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str10 = owner0.getTelephone();
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test590");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        owner0.setAddress("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner0.addPet(pet16);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test591");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner7.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet("");
        boolean boolean15 = owner7.isNew();
        java.lang.String str16 = owner7.getCity();
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processCreationForm(owner7, bindingResult17, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test592");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("");
        java.lang.String str11 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners", false);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test593");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str8 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/createOrUpdateOwnerForm", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test594");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test595");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("owners/findOwners");
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test596");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test597");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        owner0.setTelephone("owners/findOwners");
        boolean boolean14 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.springframework.samples.petclinic.owner.Visit visit19 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test598");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        owner0.setAddress("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test599");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setCity("hi!");
        boolean boolean11 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        java.lang.String str14 = owner0.getLastName();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        java.lang.Integer int17 = owner0.getId();
        owner0.setLastName("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test600");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/findOwners");
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test601");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        boolean boolean6 = owner0.isNew();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test602");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        java.lang.String str14 = owner0.getAddress();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test603");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test604");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test605");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("");
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test606");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        owner0.setTelephone("hi!");
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test607");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        java.lang.Class<?> wildcardClass10 = petList9.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test608");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!", true);
        boolean boolean16 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet17 = null;
        owner0.addPet(pet17);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test609");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test610");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        owner0.setFirstName("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test611");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", false);
        owner0.setAddress("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test612");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        java.lang.String str12 = owner0.getCity();
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test613");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test614");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.String str11 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        boolean boolean13 = owner0.isNew();
        java.lang.String str14 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test615");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner5 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test616");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/findOwners");
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test617");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        java.lang.String str7 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test618");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner9.getPet("hi!", false);
        owner9.setCity("");
        java.lang.String str17 = owner9.getAddress();
        owner9.setFirstName("");
        java.lang.String str20 = owner9.getCity();
        org.springframework.samples.petclinic.owner.Pet pet22 = owner9.getPet("owners/findOwners");
        owner9.setFirstName("");
        java.lang.String str25 = owner9.getFirstName();
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes28 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = ownerController1.processUpdateOwnerForm(owner9, bindingResult26, (int) (short) -1, redirectAttributes28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNull(pet22);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test619");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("owners/findOwners");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList16 = owner0.getPets();
        owner0.setAddress("");
        java.lang.String str19 = owner0.getTelephone();
        java.lang.String str20 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNotNull(petList16);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str19, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test620");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner0.getPets();
        java.lang.Integer int15 = owner0.getId();
        java.lang.String str16 = owner0.getAddress();
        owner0.setFirstName("hi!");
        java.lang.String str19 = owner0.getAddress();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test621");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test622");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        java.lang.String str9 = ownerController1.initUpdateOwnerForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test623");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test624");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner8.getPet("owners/createOrUpdateOwnerForm");
        owner8.setTelephone("hi!");
        boolean boolean14 = owner8.isNew();
        owner8.setFirstName("hi!");
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.ui.Model model18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processFindForm((int) (byte) 10, owner8, bindingResult17, model18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test625");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner0.getPets();
        java.lang.Integer int15 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test626");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test627");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test628");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str10 = owner0.getTelephone();
        java.lang.String str11 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test629");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        owner0.setId((java.lang.Integer) (-1));
        boolean boolean11 = owner0.isNew();
        java.lang.Integer int12 = owner0.getId();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test630");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        java.lang.String str9 = ownerController1.initFindForm();
        java.lang.String str10 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView12 = ownerController1.showOwner((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str10, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test631");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str14 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        java.lang.String str17 = owner0.getCity();
        java.lang.String str18 = owner0.getLastName();
        java.lang.String str19 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "owners/findOwners" + "'", str14, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "owners/findOwners" + "'", str17, "owners/findOwners");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test632");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        owner0.setCity("hi!");
        owner0.setAddress("hi!");
        java.lang.String str14 = owner0.getLastName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test633");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str7 = owner0.getLastName();
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test634");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test635");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("");
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test636");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initUpdateOwnerForm();
        java.lang.String str10 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner12 = ownerController1.findOwner((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str9, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str10, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test637");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test638");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test639");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        java.lang.String str14 = owner7.getFirstName();
        boolean boolean15 = owner7.isNew();
        owner7.setTelephone("owners/findOwners");
        java.lang.String str18 = owner7.getCity();
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processUpdateOwnerForm(owner7, bindingResult19, 0, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test640");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getTelephone();
        java.lang.Integer int10 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        java.lang.String str12 = owner0.getTelephone();
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test641");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView10 = ownerController1.showOwner((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test642");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test643");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("hi!");
        java.lang.String str11 = owner0.getLastName();
        owner0.setFirstName("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test644");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        java.lang.String str12 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = null;
        owner0.addPet(pet13);
        java.lang.String str15 = owner0.getAddress();
        java.lang.String str16 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest1.test645");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getCity();
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(petList13);
    }
}

