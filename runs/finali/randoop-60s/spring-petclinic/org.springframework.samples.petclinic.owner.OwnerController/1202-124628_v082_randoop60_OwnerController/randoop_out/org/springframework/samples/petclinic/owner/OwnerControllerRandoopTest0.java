package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OwnerControllerRandoopTest0 {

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
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test001");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test002");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        // The following exception was thrown during execution in test generation
        try {
            pet6.setId((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test003");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str3 = owner2.getAddress();
        org.springframework.validation.BindingResult bindingResult4 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes6 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = ownerController1.processUpdateOwnerForm(owner2, bindingResult4, (int) (byte) 0, redirectAttributes6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test004");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner2.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner2.getPet("");
        boolean boolean10 = owner2.isNew();
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processUpdateOwnerForm(owner2, bindingResult11, 100, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test005");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner3.getPet("hi!", false);
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.ui.Model model10 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = ownerController1.processFindForm((int) (byte) 100, owner3, bindingResult9, model10, redirectAttributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test006");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        // The following exception was thrown during execution in test generation
        try {
            pet7.setId((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test007");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner2.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner2.getPet((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = ownerController1.processCreationForm(owner2, bindingResult9, redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test008");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner3 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test009");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner2.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner2.getPet("");
        boolean boolean10 = owner2.isNew();
        java.lang.String str11 = owner2.getCity();
        java.lang.Integer int12 = owner2.getId();
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes14 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = ownerController1.processCreationForm(owner2, bindingResult13, redirectAttributes14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(int12);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test010");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test011");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test012");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner3.getPet((java.lang.Integer) 10);
        owner3.setAddress("hi!");
        org.springframework.validation.BindingResult bindingResult10 = null;
        org.springframework.ui.Model model11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processFindForm(10, owner3, bindingResult10, model11, redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test013");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test014");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        java.lang.String str6 = owner3.getCity();
        owner3.setId((java.lang.Integer) 0);
        owner3.setFirstName("hi!");
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processCreationForm(owner3, bindingResult11, redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test015");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test016");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test017");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test018");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Visit visit2 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test019");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test020");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        owner4.setAddress("hi!");
        java.lang.String str11 = owner4.getFirstName();
        java.lang.String str12 = owner4.getLastName();
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.ui.Model model14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processFindForm((int) (byte) -1, owner4, bindingResult13, model14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test021");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner3.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner3.getPet("");
        boolean boolean11 = owner3.isNew();
        java.lang.String str12 = owner3.getCity();
        java.lang.Integer int13 = owner3.getId();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner3, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNull(int13);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test022");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = ownerController1.findOwner((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test023");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.web.bind.WebDataBinder webDataBinder2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test024");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test025");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = ownerController1.findOwner((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test026");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner2.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner2.getPet((java.lang.Integer) 1);
        java.lang.String str9 = owner2.getAddress();
        owner2.setCity("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processCreationForm(owner2, bindingResult12, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test027");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getCity();
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test028");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test029");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        java.lang.String str6 = owner3.getCity();
        owner3.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner3.getFirstName();
        java.lang.String str10 = owner3.getFirstName();
        owner3.setId((java.lang.Integer) 100);
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processUpdateOwnerForm(owner3, bindingResult13, (int) ' ', redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test030");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test031");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner5 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test032");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner4.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner4.getPet("");
        boolean boolean12 = owner4.isNew();
        java.lang.String str13 = owner4.getCity();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processUpdateOwnerForm(owner4, bindingResult14, 1, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test033");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test034");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test035");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        owner4.setAddress("hi!");
        java.lang.String str11 = owner4.getFirstName();
        java.lang.String str12 = owner4.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = null;
        owner4.addPet(pet13);
        org.springframework.samples.petclinic.owner.Pet pet17 = owner4.getPet("hi!", false);
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processUpdateOwnerForm(owner4, bindingResult18, 10, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test036");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner4.getPet((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processCreationForm(owner4, bindingResult11, redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test037");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner4.getPet((java.lang.Integer) 1);
        java.lang.String str11 = owner4.getAddress();
        owner4.setCity("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.ui.Model model15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processFindForm(100, owner4, bindingResult14, model15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test038");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        java.lang.String str10 = owner0.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test039");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test040");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test041");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView4 = ownerController1.showOwner((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test042");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView6 = ownerController1.showOwner(0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test043");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test044");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test045");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test046");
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
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test047");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        java.lang.String str3 = owner0.getTelephone();
        boolean boolean4 = owner0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test048");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass8 = pet7.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test049");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        java.lang.String str2 = owner0.getLastName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test050");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView5 = ownerController1.showOwner((int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test051");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str8 = owner7.getAddress();
        java.lang.String str9 = owner7.getCity();
        java.lang.String str10 = owner7.getTelephone();
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processCreationForm(owner7, bindingResult11, redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test052");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = null;
        org.springframework.validation.BindingResult bindingResult6 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = ownerController1.processUpdateOwnerForm(owner5, bindingResult6, (int) '4', redirectAttributes8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test053");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        java.lang.String str6 = owner3.getCity();
        owner3.setId((java.lang.Integer) 0);
        owner3.setLastName("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processUpdateOwnerForm(owner3, bindingResult11, 10, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test054");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.Class<?> wildcardClass2 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test055");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        java.lang.String str11 = owner6.toString();
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processCreationForm(owner6, bindingResult12, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test056");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass8 = pet7.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test057");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner5.getPets();
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.ui.Model model13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes14 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = ownerController1.processFindForm((int) 'a', owner5, bindingResult12, model13, redirectAttributes14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(petList11);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test058");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        java.lang.String str7 = owner4.getCity();
        owner4.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner4.getPets();
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processUpdateOwnerForm(owner4, bindingResult11, (int) (short) 100, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test059");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getCity();
        owner6.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner6.getPets();
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processUpdateOwnerForm(owner6, bindingResult13, (int) 'a', redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(petList12);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test060");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test061");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.Integer int12 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test062");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test063");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getCity();
        owner6.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner6.getPets();
        java.lang.String str13 = owner6.getAddress();
        java.lang.String str14 = owner6.getAddress();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.ui.Model model16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processFindForm((int) (byte) 100, owner6, bindingResult15, model16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test064");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) (-1));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test065");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test066");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView6 = ownerController1.showOwner((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test067");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test068");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView5 = ownerController1.showOwner((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test069");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setLastName("owners/findOwners");
        boolean boolean13 = owner5.isNew();
        owner5.setId((java.lang.Integer) 100);
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processUpdateOwnerForm(owner5, bindingResult16, (int) (byte) 1, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test070");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner5.getPet("hi!", false);
        owner5.setCity("");
        owner5.setTelephone("hi!");
        owner5.setCity("hi!");
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processUpdateOwnerForm(owner5, bindingResult17, (-1), redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test071");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.Class<?> wildcardClass11 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test072");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView8 = ownerController1.showOwner(10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test073");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test074");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test075");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str12 = owner7.getAddress();
        owner7.setCity("hi!");
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.ui.Model model16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processFindForm(0, owner7, bindingResult15, model16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test076");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 10);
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
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test077");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        java.lang.Class<?> wildcardClass14 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test078");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test079");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test080");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView6 = ownerController1.showOwner((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test081");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Integer int8 = owner0.getId();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test082");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test083");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test084");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 1);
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
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test085");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner5.getPets();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processUpdateOwnerForm(owner5, bindingResult14, (int) '4', redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test086");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner8 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test087");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test088");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView5 = ownerController1.showOwner(0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test089");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setId((java.lang.Integer) (-1));
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test090");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str10 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test091");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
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
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test092");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        java.lang.String str11 = owner6.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner6, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test093");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", true);
        owner0.setCity("hi!");
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test094");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        java.lang.String str7 = owner4.getCity();
        owner4.setId((java.lang.Integer) 0);
        owner4.setAddress("owners/createOrUpdateOwnerForm");
        owner4.setId((java.lang.Integer) 10);
        owner4.setAddress("owners/createOrUpdateOwnerForm");
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.ui.Model model17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processFindForm(0, owner4, bindingResult16, model17, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test095");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test096");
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
        boolean boolean14 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test097");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner7.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processUpdateOwnerForm(owner7, bindingResult14, (int) 'a', redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test098");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test099");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        owner0.setLastName("hi!");
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test100");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        // The following exception was thrown during execution in test generation
        try {
            pet10.setId((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test101");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getCity();
        owner6.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner6.getPets();
        java.lang.String str13 = owner6.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner6.getPets();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner6.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet17 = null;
        owner6.addPet(pet17);
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processUpdateOwnerForm(owner6, bindingResult19, (int) 'a', redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test102");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test103");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test104");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setCity("");
        java.lang.String str5 = owner2.getCity();
        owner2.setId((java.lang.Integer) 0);
        owner2.setFirstName("hi!");
        owner2.setLastName("");
        java.lang.String str12 = owner2.getLastName();
        java.lang.String str13 = owner2.getLastName();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner2, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test105");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test106");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test107");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        java.lang.String str6 = owner3.getCity();
        owner3.setId((java.lang.Integer) 0);
        owner3.setId((java.lang.Integer) 0);
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processCreationForm(owner3, bindingResult11, redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test108");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test109");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner4.getPet((java.lang.Integer) 1);
        java.lang.String str11 = owner4.getAddress();
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processCreationForm(owner4, bindingResult12, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test110");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner5.getPets();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner5.getPets();
        java.lang.String str15 = owner5.toString();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processCreationForm(owner5, bindingResult16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNotNull(petList14);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test111");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean5 = owner4.isNew();
        org.springframework.validation.BindingResult bindingResult6 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = ownerController1.processCreationForm(owner4, bindingResult6, redirectAttributes7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test112");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test113");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test114");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        boolean boolean6 = owner0.isNew();
        owner0.setFirstName("hi!");
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test115");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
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
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test116");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        boolean boolean8 = owner0.isNew();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test117");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        java.lang.String str7 = owner4.getCity();
        java.lang.String str8 = owner4.getAddress();
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = ownerController1.processUpdateOwnerForm(owner4, bindingResult9, (int) '#', redirectAttributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test118");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test119");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.toString();
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test120");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test121");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test122");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test123");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setFirstName("hi!");
        owner5.setLastName("");
        owner5.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str17 = owner5.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner5.getPet("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processCreationForm(owner5, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test124");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner6.getPet((java.lang.Integer) 1);
        java.lang.String str13 = owner6.getAddress();
        java.lang.String str14 = owner6.getCity();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processUpdateOwnerForm(owner6, bindingResult15, 100, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test125");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test126");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        owner6.setAddress("hi!");
        java.lang.String str13 = owner6.getFirstName();
        owner6.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner6.addPet(pet16);
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processUpdateOwnerForm(owner6, bindingResult18, (int) '4', redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test127");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", true);
        owner0.setTelephone("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test128");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        java.lang.String str12 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test129");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        boolean boolean14 = owner7.isNew();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner7.getPet((java.lang.Integer) (-1));
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.ui.Model model18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processFindForm(0, owner7, bindingResult17, model18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test130");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.String str2 = owner0.getCity();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test131");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner7.getPet((java.lang.Integer) 1);
        java.lang.String str14 = owner7.getCity();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processCreationForm(owner7, bindingResult15, redirectAttributes16);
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
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test132");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView6 = ownerController1.showOwner((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test133");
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
        java.lang.String str12 = owner7.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 1);
        java.lang.String str15 = owner7.getLastName();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processUpdateOwnerForm(owner7, bindingResult16, (int) (short) -1, redirectAttributes18);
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
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test134");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test135");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner5.getPet("hi!", false);
        owner5.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner5.getPets();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner5, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test136");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner5 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test137");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test138");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str11 = owner0.toString();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test139");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test140");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        owner0.setAddress("owners/findOwners");
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test141");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        owner0.setAddress("");
        java.lang.Integer int16 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(int16);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test142");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getFirstName();
        java.lang.Class<?> wildcardClass12 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test143");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner4.getPet((java.lang.Integer) 10);
        owner4.setAddress("hi!");
        java.lang.String str11 = owner4.getFirstName();
        java.lang.String str12 = owner4.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = null;
        owner4.addPet(pet13);
        org.springframework.samples.petclinic.owner.Pet pet17 = owner4.getPet("hi!", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList18 = owner4.getPets();
        java.lang.Integer int19 = owner4.getId();
        org.springframework.samples.petclinic.owner.Pet pet21 = owner4.getPet((java.lang.Integer) 100);
        org.springframework.validation.BindingResult bindingResult22 = null;
        org.springframework.ui.Model model23 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes24 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str25 = ownerController1.processFindForm((int) (short) 10, owner4, bindingResult22, model23, redirectAttributes24);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNotNull(petList18);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNull(pet21);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test144");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test145");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        java.lang.String str7 = owner4.getCity();
        owner4.setId((java.lang.Integer) 0);
        owner4.setLastName("owners/findOwners");
        owner4.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner4.getPet((java.lang.Integer) (-1));
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processCreationForm(owner4, bindingResult16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test146");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        owner0.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test147");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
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
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test148");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str12 = owner7.toString();
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processUpdateOwnerForm(owner7, bindingResult13, (int) (short) 10, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test149");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getTelephone();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test150");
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
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test151");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getCity();
        owner6.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner6.getPets();
        java.lang.String str13 = owner6.getAddress();
        java.lang.String str14 = owner6.getAddress();
        owner6.setCity("hi!");
        boolean boolean17 = owner6.isNew();
        org.springframework.samples.petclinic.owner.Pet pet18 = null;
        owner6.addPet(pet18);
        java.lang.String str20 = owner6.getAddress();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = ownerController1.processUpdateOwnerForm(owner6, bindingResult21, (int) (byte) 100, redirectAttributes23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test152");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        owner7.setId((java.lang.Integer) 0);
        owner7.setAddress("owners/createOrUpdateOwnerForm");
        owner7.setId((java.lang.Integer) 10);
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
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test153");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        java.lang.String str11 = owner6.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner6, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test154");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test155");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) (short) 10);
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
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test156");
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
        java.lang.Integer int14 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test157");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test158");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test159");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test160");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test161");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        owner0.setId((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/findOwners");
        owner0.setLastName("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test162");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test163");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test164");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView5 = ownerController1.showOwner(0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test165");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner5.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner5.addPet(pet11);
        org.springframework.validation.BindingResult bindingResult13 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processUpdateOwnerForm(owner5, bindingResult13, 0, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test166");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test167");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test168");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int13 = pet12.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test169");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test170");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test171");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.Class<?> wildcardClass5 = ownerController1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test172");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test173");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        boolean boolean10 = owner0.isNew();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test174");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = null;
        org.springframework.validation.BindingResult bindingResult6 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = ownerController1.processUpdateOwnerForm(owner5, bindingResult6, (int) '4', redirectAttributes8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test175");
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
        java.lang.String str15 = owner0.getAddress();
        java.lang.String str16 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "owners/findOwners" + "'", str14, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "owners/findOwners" + "'", str15, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "owners/findOwners" + "'", str16, "owners/findOwners");
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test176");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView5 = ownerController1.showOwner((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test177");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setId((java.lang.Integer) (-1));
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test178");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test179");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.String str11 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test180");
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
        java.lang.String str17 = owner0.getAddress();
        owner0.setAddress("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNotNull(petList16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test181");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        boolean boolean8 = owner0.isNew();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test182");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test183");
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
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner(10);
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
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test184");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test185");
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
        org.springframework.samples.petclinic.owner.Pet pet12 = owner8.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner8.getPet((java.lang.Integer) 1);
        java.lang.String str15 = owner8.getAddress();
        owner8.setCity("owners/findOwners");
        owner8.setAddress("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processCreationForm(owner8, bindingResult20, redirectAttributes21);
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
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test186");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setCity("");
        java.lang.String str13 = owner10.getCity();
        owner10.setId((java.lang.Integer) 0);
        owner10.setFirstName("hi!");
        owner10.setLastName("");
        java.lang.String str20 = owner10.getLastName();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.ui.Model model22 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = ownerController1.processFindForm(0, owner10, bindingResult21, model22, redirectAttributes23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test187");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.lang.String str9 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test188");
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
        java.lang.String str13 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test189");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test190");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test191");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str10 = owner0.toString();
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test192");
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
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertNotNull(petList17);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test193");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner8 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test194");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test195");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.Integer int7 = owner0.getId();
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test196");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test197");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        owner0.setLastName("");
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test198");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str13 = owner0.getCity();
        owner0.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet18 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "owners/findOwners" + "'", str13, "owners/findOwners");
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test199");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        owner0.setCity("owners/findOwners");
        java.lang.Class<?> wildcardClass11 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test200");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test201");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        java.lang.String str8 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test202");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getCity();
        owner0.setLastName("hi!");
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test203");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test204");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getCity();
        owner6.setId((java.lang.Integer) 0);
        owner6.setLastName("owners/findOwners");
        boolean boolean14 = owner6.isNew();
        owner6.setId((java.lang.Integer) 100);
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processCreationForm(owner6, bindingResult17, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test205");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test206");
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
            org.springframework.web.servlet.ModelAndView modelAndView10 = ownerController1.showOwner((int) (short) 1);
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
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test207");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        java.lang.String str11 = owner8.getCity();
        owner8.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner8.getPets();
        java.lang.String str15 = owner8.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList16 = owner8.getPets();
        java.lang.String str17 = owner8.getFirstName();
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.ui.Model model19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processFindForm(10, owner8, bindingResult18, model19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(petList16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test208");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        java.lang.String str7 = owner4.getCity();
        owner4.setId((java.lang.Integer) 0);
        owner4.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner4.getPets();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) (-1));
        java.lang.String str15 = owner4.getTelephone();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.ui.Model model17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processFindForm(0, owner4, bindingResult16, model17, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test209");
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
        java.lang.String str17 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test210");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView3 = ownerController1.showOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test211");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test212");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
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
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test213");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getTelephone();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 1);
        owner0.setLastName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test214");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) (-1));
        owner0.setLastName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test215");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        owner7.setId((java.lang.Integer) 0);
        owner7.setAddress("owners/createOrUpdateOwnerForm");
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processUpdateOwnerForm(owner7, bindingResult15, (int) (short) 0, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test216");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        java.lang.String str10 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test217");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) (-1));
        owner0.setLastName("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test218");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        boolean boolean12 = owner0.isNew();
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test219");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        java.lang.String str12 = owner0.toString();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test220");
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
        java.lang.String str14 = owner7.getAddress();
        owner7.setFirstName("hi!");
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processUpdateOwnerForm(owner7, bindingResult17, (int) (short) 10, redirectAttributes19);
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test221");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        java.lang.String str14 = owner7.getFirstName();
        java.lang.String str15 = owner7.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner7.addPet(pet16);
        boolean boolean18 = owner7.isNew();
        org.springframework.samples.petclinic.owner.Pet pet20 = owner7.getPet("hi!");
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = ownerController1.processUpdateOwnerForm(owner7, bindingResult21, (int) ' ', redirectAttributes23);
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
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(pet20);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test222");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test223");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        java.lang.String str14 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test224");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners", true);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = pet14.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test225");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getAddress();
        org.springframework.validation.BindingResult bindingResult10 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processUpdateOwnerForm(owner6, bindingResult10, (int) '4', redirectAttributes12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test226");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        boolean boolean8 = owner0.isNew();
        owner0.setTelephone("owners/findOwners");
        owner0.setLastName("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test227");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test228");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView6 = ownerController1.showOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test229");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Visit visit14 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test230");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", true);
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test231");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        boolean boolean10 = owner0.isNew();
        java.lang.String str11 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test232");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getAddress();
        java.lang.String str10 = owner0.getLastName();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test233");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet("");
        owner6.setId((java.lang.Integer) (-1));
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processCreationForm(owner6, bindingResult16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test234");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        owner0.setTelephone("owners/findOwners");
        java.lang.Class<?> wildcardClass14 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test235");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test236");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner5.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner5.getPet((java.lang.Integer) 1);
        java.lang.String str13 = owner5.getLastName();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processUpdateOwnerForm(owner5, bindingResult14, (int) (short) 0, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test237");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        owner6.setAddress("hi!");
        java.lang.String str13 = owner6.getFirstName();
        java.lang.String str14 = owner6.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet15 = null;
        owner6.addPet(pet15);
        org.springframework.samples.petclinic.owner.Pet pet19 = owner6.getPet("hi!", false);
        java.lang.String str20 = owner6.toString();
        owner6.setTelephone("owners/createOrUpdateOwnerForm");
        org.springframework.validation.BindingResult bindingResult23 = null;
        org.springframework.ui.Model model24 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes25 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = ownerController1.processFindForm((int) 'a', owner6, bindingResult23, model24, redirectAttributes25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test238");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner0.getPets();
        java.lang.Class<?> wildcardClass15 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test239");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        java.lang.String str10 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test240");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test241");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        owner7.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        java.lang.String str14 = owner7.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner7.getPets();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner7.getPet("hi!");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processCreationForm(owner7, bindingResult18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(petList15);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test242");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setFirstName("");
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test243");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getTelephone();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 1);
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test244");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.toString();
        java.lang.String str10 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test245");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        java.lang.String str11 = owner8.getAddress();
        java.lang.String str12 = owner8.toString();
        java.lang.String str13 = owner8.toString();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.ui.Model model15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processFindForm((int) (short) 1, owner8, bindingResult14, model15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test246");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test247");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setFirstName("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test248");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test249");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        boolean boolean14 = owner7.isNew();
        java.lang.String str15 = owner7.toString();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processCreationForm(owner7, bindingResult16, redirectAttributes17);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test250");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        java.lang.String str9 = owner6.getAddress();
        java.lang.String str10 = owner6.toString();
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processUpdateOwnerForm(owner6, bindingResult11, 0, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test251");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test252");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = null;
        org.springframework.validation.BindingResult bindingResult8 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = ownerController1.processUpdateOwnerForm(owner7, bindingResult8, (-1), redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test253");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setId((java.lang.Integer) 0);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getLastName();
        owner0.setLastName("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test254");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner(1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test255");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet("");
        owner6.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner6.getPet("hi!");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.ui.Model model19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processFindForm((int) (byte) 1, owner6, bindingResult18, model19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test256");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test257");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test258");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test259");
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
        java.lang.String str13 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test260");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        owner0.setId((java.lang.Integer) (-1));
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test261");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test262");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        java.lang.String str11 = owner8.getCity();
        owner8.setId((java.lang.Integer) 0);
        java.lang.String str14 = owner8.getFirstName();
        java.lang.String str15 = owner8.getAddress();
        java.lang.String str16 = owner8.getTelephone();
        owner8.setTelephone("hi!");
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.ui.Model model20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processFindForm((int) '4', owner8, bindingResult19, model20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test263");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("owners/createOrUpdateOwnerForm", false);
        boolean boolean17 = owner0.isNew();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test264");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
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
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test265");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test266");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/findOwners", true);
        java.lang.String str12 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test267");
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
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str17 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test268");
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
            org.springframework.web.servlet.ModelAndView modelAndView10 = ownerController1.showOwner(0);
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
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test269");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test270");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(petList7);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test271");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test272");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        boolean boolean11 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test273");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setAddress("owners/findOwners");
        java.lang.String str10 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test274");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test275");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test276");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test277");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNotNull(petList10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test278");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.toString();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test279");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setAddress("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/findOwners", true);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test280");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        java.lang.String str14 = owner7.getFirstName();
        java.lang.String str15 = owner7.getLastName();
        owner7.setId((java.lang.Integer) 100);
        java.lang.Integer int18 = owner7.getId();
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.ui.Model model20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = ownerController1.processFindForm((int) (byte) 10, owner7, bindingResult19, model20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 100 + "'", int18 == 100);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test281");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner9 = ownerController1.findOwner((java.lang.Integer) 1);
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
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test282");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test283");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        boolean boolean6 = owner0.isNew();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test284");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test285");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 10);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("");
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test286");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.toString();
        java.lang.String str13 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test287");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str13 = owner0.getLastName();
        boolean boolean14 = owner0.isNew();
        java.lang.String str15 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test288");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner(10);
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
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test289");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test290");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test291");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test292");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        java.lang.String str12 = owner0.toString();
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test293");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList6);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test294");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test295");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test296");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test297");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test298");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test299");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test300");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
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
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test301");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("");
        java.lang.String str11 = owner0.getTelephone();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test302");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test303");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner5.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner5.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner5.getPet("hi!");
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = ownerController1.processCreationForm(owner5, bindingResult15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test304");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test305");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        java.lang.String str12 = owner0.toString();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test306");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/findOwners");
        java.lang.Integer int11 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int15 = pet14.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test307");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        boolean boolean13 = owner0.isNew();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test308");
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
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet("", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test309");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test310");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setAddress("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test311");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test312");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        boolean boolean7 = owner0.isNew();
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test313");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setCity("");
        java.lang.String str12 = owner9.getCity();
        owner9.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner9.getPets();
        java.lang.String str16 = owner9.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner9.getPets();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner9.getPet((java.lang.Integer) 100);
        owner9.setAddress("owners/createOrUpdateOwnerForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList22 = owner9.getPets();
        owner9.setAddress("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.ui.Model model26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = ownerController1.processFindForm(10, owner9, bindingResult25, model26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(petList15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertNotNull(petList22);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test314");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.Integer int11 = owner0.getId();
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test315");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) (-1));
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test316");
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
        owner7.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner7.getPet("owners/createOrUpdateOwnerForm", true);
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
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test317");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner6.getPet((java.lang.Integer) 1);
        java.lang.String str13 = owner6.getCity();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = ownerController1.processCreationForm(owner6, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test318");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test319");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getTelephone();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test320");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        owner0.setAddress("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        java.lang.String str11 = owner0.toString();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test321");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        owner0.setAddress("owners/findOwners");
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test322");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test323");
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
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView11 = ownerController1.showOwner((int) (byte) -1);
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
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test324");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test325");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test326");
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
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str17 = owner0.getTelephone();
        java.lang.Class<?> wildcardClass18 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test327");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners");
        owner0.setFirstName("");
        java.lang.String str16 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test328");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = null;
        org.springframework.validation.BindingResult bindingResult10 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = ownerController1.processUpdateOwnerForm(owner9, bindingResult10, (int) ' ', redirectAttributes12);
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
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test329");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        java.lang.String str6 = owner0.getLastName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test330");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test331");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test332");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test333");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test334");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test335");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners");
        java.lang.String str15 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str15, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test336");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test337");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getAddress();
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test338");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("");
        boolean boolean6 = owner0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test339");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test340");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet("");
        owner6.setId((java.lang.Integer) (-1));
        java.lang.Integer int16 = owner6.getId();
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = ownerController1.processCreationForm(owner6, bindingResult17, redirectAttributes18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test341");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setCity("");
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test342");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str13 = owner0.getCity();
        java.lang.Class<?> wildcardClass14 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "owners/findOwners" + "'", str13, "owners/findOwners");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test343");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test344");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getCity();
        owner0.setLastName("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test345");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner9.getPet((java.lang.Integer) 10);
        java.lang.String str14 = owner9.toString();
        org.springframework.samples.petclinic.owner.Pet pet15 = null;
        owner9.addPet(pet15);
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processUpdateOwnerForm(owner9, bindingResult17, (-1), redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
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
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test346");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setId((java.lang.Integer) 0);
        owner0.setTelephone("");
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test347");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setAddress("owners/findOwners");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test348");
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
        java.lang.String str16 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet("hi!", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str16, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test349");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getCity();
        java.lang.Integer int13 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNull(int13);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test350");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test351");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test352");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str10 = owner9.getAddress();
        org.springframework.validation.BindingResult bindingResult11 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = ownerController1.processUpdateOwnerForm(owner9, bindingResult11, 100, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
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
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test353");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        java.lang.String str7 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test354");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str13 = owner0.getLastName();
        java.lang.String str14 = owner0.toString();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test355");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getAddress();
        boolean boolean10 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test356");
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
        org.springframework.web.bind.WebDataBinder webDataBinder11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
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
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test357");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test358");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test359");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test360");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setFirstName("hi!");
        owner5.setLastName("");
        owner5.setTelephone("owners/createOrUpdateOwnerForm");
        owner5.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet20 = owner5.getPet("owners/findOwners");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList21 = owner5.getPets();
        owner5.setAddress("");
        org.springframework.validation.BindingResult bindingResult24 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes25 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = ownerController1.processCreationForm(owner5, bindingResult24, redirectAttributes25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(pet20);
        org.junit.Assert.assertNotNull(petList21);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test361");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit13 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test362");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        owner7.setId((java.lang.Integer) 0);
        owner7.setFirstName("hi!");
        java.lang.String str15 = owner7.getFirstName();
        owner7.setCity("owners/createOrUpdateOwnerForm");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.ui.Model model19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processFindForm(0, owner7, bindingResult18, model19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test363");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        java.lang.String str7 = ownerController1.initFindForm();
        java.lang.String str8 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner10 = ownerController1.findOwner((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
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
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test364");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test365");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner7.getPet("hi!", false);
        owner7.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner7.getPets();
        owner7.setFirstName("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processUpdateOwnerForm(owner7, bindingResult18, (int) (short) 1, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList15);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test366");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getLastName();
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test367");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test368");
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
        org.springframework.web.bind.WebDataBinder webDataBinder10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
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
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test369");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getAddress();
        java.lang.String str12 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str11, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test370");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView8 = ownerController1.showOwner((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test371");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test372");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test373");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getAddress();
        java.lang.String str11 = owner7.toString();
        owner7.setLastName("owners/findOwners");
        boolean boolean14 = owner7.isNew();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner7.getPet((java.lang.Integer) 10);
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
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test374");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner7.getPet((java.lang.Integer) 10);
        owner7.setAddress("hi!");
        java.lang.String str14 = owner7.getAddress();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.ui.Model model16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = ownerController1.processFindForm(0, owner7, bindingResult15, model16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test375");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = null;
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.ui.Model model10 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = ownerController1.processFindForm((int) (short) 0, owner8, bindingResult9, model10, redirectAttributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.getLastName()\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test376");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner3.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner3.getAddress();
        owner3.setCity("hi!");
        java.lang.String str11 = owner3.getAddress();
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes14 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = ownerController1.processUpdateOwnerForm(owner3, bindingResult12, (int) '4', redirectAttributes14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test377");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView7 = ownerController1.showOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test378");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = ownerController1.findOwner((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test379");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        java.lang.String str8 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setCity("");
        java.lang.String str12 = owner9.getCity();
        owner9.setId((java.lang.Integer) 0);
        owner9.setFirstName("hi!");
        owner9.setLastName("");
        owner9.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str21 = owner9.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = owner9.getPet("owners/findOwners");
        java.lang.Integer int24 = owner9.getId();
        java.lang.String str25 = owner9.getTelephone();
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = ownerController1.processCreationForm(owner9, bindingResult26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/findOwners" + "'", str8, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str25, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test380");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test381");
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
        java.lang.String str11 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str8, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "owners/findOwners" + "'", str9, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str10, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test382");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("", false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test383");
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
        java.lang.String str15 = owner0.getAddress();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test384");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test385");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        owner0.setId((java.lang.Integer) (-1));
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test386");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int8 = pet7.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test387");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        java.lang.String str14 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str14, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test388");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        java.lang.String str3 = owner0.getTelephone();
        java.lang.Integer int4 = owner0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test389");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        java.lang.String str11 = owner8.getCity();
        owner8.setId((java.lang.Integer) 0);
        owner8.setFirstName("hi!");
        owner8.setLastName("");
        owner8.setFirstName("hi!");
        java.lang.String str20 = owner8.toString();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.ui.Model model22 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = ownerController1.processFindForm(100, owner8, bindingResult21, model22, redirectAttributes23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test390");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test391");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 1);
        // The following exception was thrown during execution in test generation
        try {
            pet12.setId((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test392");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.lang.String str9 = owner0.toString();
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test393");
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
        org.springframework.samples.petclinic.owner.Pet pet21 = owner0.getPet("hi!", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNotNull(petList16);
        org.junit.Assert.assertNull(pet21);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test394");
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
        java.lang.String str14 = owner0.getTelephone();
        owner0.setTelephone("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test395");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners", false);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test396");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("owners/createOrUpdateOwnerForm");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test397");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        boolean boolean11 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit13 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test398");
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
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str18 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet19 = null;
        owner0.addPet(pet19);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList21 = owner0.getPets();
        java.lang.String str22 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertNotNull(petList21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test399");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        owner0.setId((java.lang.Integer) (-1));
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test400");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        java.lang.String str6 = owner0.toString();
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str9 = owner0.toString();
        java.lang.String str10 = owner0.toString();
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test401");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners");
        owner0.setLastName("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test402");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test403");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        owner0.setLastName("hi!");
        java.lang.Integer int12 = owner0.getId();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(int12);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test404");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str7 = owner0.getAddress();
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test405");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getCity();
        java.lang.String str3 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("", false);
        java.lang.String str7 = owner0.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test406");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        owner0.setLastName("");
        boolean boolean11 = owner0.isNew();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test407");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("owners/createOrUpdateOwnerForm", false);
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test408");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test409");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner0.getPets();
        boolean boolean15 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner0.addPet(pet16);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test410");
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
            org.springframework.web.servlet.ModelAndView modelAndView10 = ownerController1.showOwner(100);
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
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test411");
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
        java.lang.String str14 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test412");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        owner0.setCity("owners/findOwners");
        boolean boolean11 = owner0.isNew();
        java.lang.Class<?> wildcardClass12 = owner0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test413");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        java.lang.String str10 = owner0.toString();
        org.springframework.samples.petclinic.owner.Visit visit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test414");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        boolean boolean11 = owner0.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test415");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        owner0.setCity("");
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test416");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test417");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        owner0.setAddress("");
        java.lang.String str16 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test418");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test419");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setCity("hi!");
        boolean boolean11 = owner0.isNew();
        owner0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test420");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.Integer int5 = owner0.getId();
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test421");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        boolean boolean8 = owner0.isNew();
        owner0.setLastName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test422");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getAddress();
        owner0.setCity("hi!");
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test423");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        java.lang.String str12 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test424");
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
        java.lang.String str15 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner0.addPet(pet16);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "owners/findOwners" + "'", str11, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "owners/findOwners" + "'", str14, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "owners/findOwners" + "'", str15, "owners/findOwners");
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test425");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str6 = owner0.getFirstName();
        java.lang.Integer int7 = owner0.getId();
        java.lang.String str8 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test426");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test427");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", true);
        java.lang.String str13 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test428");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str10 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        java.lang.Integer int13 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int13);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test429");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.Class<?> wildcardClass3 = ownerController1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test430");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        owner0.setCity("");
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test431");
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
        owner0.setAddress("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test432");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str8 = owner0.getTelephone();
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        java.lang.String str11 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test433");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
        boolean boolean6 = owner0.isNew();
        java.lang.String str7 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test434");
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
        java.lang.String str17 = owner0.getFirstName();
        owner0.setLastName("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test435");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        owner0.setTelephone("owners/createOrUpdateOwnerForm");
        java.lang.String str12 = owner0.getAddress();
        boolean boolean13 = owner0.isNew();
        owner0.setLastName("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test436");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        owner0.setCity("owners/findOwners");
        boolean boolean11 = owner0.isNew();
        owner0.setFirstName("owners/findOwners");
        java.lang.String str14 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test437");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getAddress();
        owner0.setFirstName("hi!");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test438");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner((int) (byte) 0);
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
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test439");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner(1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/findOwners" + "'", str7, "owners/findOwners");
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test440");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test441");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initCreationForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test442");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        owner0.setAddress("");
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test443");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet2 = null;
        owner0.addPet(pet2);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test444");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setCity("");
        java.lang.String str8 = owner5.getCity();
        owner5.setId((java.lang.Integer) 0);
        owner5.setAddress("owners/createOrUpdateOwnerForm");
        java.lang.String str13 = owner5.getTelephone();
        owner5.setFirstName("owners/createOrUpdateOwnerForm");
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
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test445");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test446");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setCity("");
        owner4.setTelephone("");
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = ownerController1.processUpdateOwnerForm(owner4, bindingResult9, (-1), redirectAttributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test447");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner11 = ownerController1.findOwner((java.lang.Integer) (-1));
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
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test448");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initCreationForm();
        java.lang.String str6 = ownerController1.initFindForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView9 = ownerController1.showOwner((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str7, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test449");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/findOwners", true);
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test450");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test451");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.toString();
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test452");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setCity("");
        java.lang.String str10 = owner7.getCity();
        owner7.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        java.lang.String str14 = owner7.getAddress();
        java.lang.String str15 = owner7.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList16 = owner7.getPets();
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.ui.Model model18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processFindForm((int) (byte) 1, owner7, bindingResult17, model18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(petList16);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test453");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.toString();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test454");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        java.lang.String str4 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test455");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test456");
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
        owner0.setAddress("owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test457");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setFirstName("");
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!", true);
        owner0.setLastName("owners/findOwners");
        java.lang.String str18 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "owners/findOwners" + "'", str18, "owners/findOwners");
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test458");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        java.lang.String str7 = ownerController1.initUpdateOwnerForm();
        java.lang.String str8 = ownerController1.initUpdateOwnerForm();
        java.lang.String str9 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView11 = ownerController1.showOwner(0);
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
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test459");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test460");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getFirstName();
        owner0.setTelephone("owners/findOwners");
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test461");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        boolean boolean11 = owner0.isNew();
        java.lang.String str12 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test462");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.toString();
        java.lang.String str9 = owner0.getLastName();
        owner0.setTelephone("owners/findOwners");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test463");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Visit visit13 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test464");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str5 = owner0.getAddress();
        java.lang.String str6 = owner0.getTelephone();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test465");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test466");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner6.getPet((java.lang.Integer) 10);
        owner6.setAddress("hi!");
        java.lang.String str13 = owner6.getFirstName();
        java.lang.String str14 = owner6.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet15 = null;
        owner6.addPet(pet15);
        org.springframework.samples.petclinic.owner.Pet pet19 = owner6.getPet("hi!", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList20 = owner6.getPets();
        java.lang.Integer int21 = owner6.getId();
        java.lang.String str22 = owner6.getAddress();
        owner6.setFirstName("hi!");
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.ui.Model model26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = ownerController1.processFindForm(0, owner6, bindingResult25, model26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertNotNull(petList20);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test467");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = null;
        org.springframework.validation.BindingResult bindingResult7 = null;
        org.springframework.ui.Model model8 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes9 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = ownerController1.processFindForm((int) (short) -1, owner6, bindingResult7, model8, redirectAttributes9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.getLastName()\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test468");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("");
        java.lang.Class<?> wildcardClass11 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test469");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        java.lang.String str6 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/findOwners" + "'", str6, "owners/findOwners");
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test470");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners");
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test471");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        boolean boolean8 = owner0.isNew();
        owner0.setId((java.lang.Integer) 100);
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test472");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        boolean boolean7 = owner0.isNew();
        owner0.setFirstName("owners/findOwners");
        boolean boolean10 = owner0.isNew();
        java.lang.String str11 = owner0.getLastName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test473");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("hi!", false);
        owner8.setCity("");
        java.lang.String str16 = owner8.getFirstName();
        java.lang.String str17 = owner8.getCity();
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.ui.Model model19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = ownerController1.processFindForm((int) (byte) 1, owner8, bindingResult18, model19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test474");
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
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setCity("");
        java.lang.String str13 = owner10.getAddress();
        java.lang.String str14 = owner10.toString();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner10.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet19 = owner10.getPet((java.lang.Integer) (-1));
        java.lang.String str20 = owner10.toString();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = ownerController1.processUpdateOwnerForm(owner10, bindingResult21, 1, redirectAttributes23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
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
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test475");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initFindForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ownerController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test476");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = ownerController1.findOwner((java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test477");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("owners/createOrUpdateOwnerForm", true);
        java.lang.String str13 = owner0.getLastName();
        owner0.setAddress("owners/findOwners");
        java.lang.String str16 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test478");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        java.lang.String str10 = owner0.toString();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test479");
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
            org.springframework.web.servlet.ModelAndView modelAndView12 = ownerController1.showOwner((int) (short) 10);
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
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test480");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        owner0.setCity("hi!");
        java.lang.String str10 = owner0.toString();
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test481");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        java.lang.String str5 = ownerController1.initFindForm();
        java.lang.String str6 = ownerController1.initCreationForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.web.servlet.ModelAndView modelAndView8 = ownerController1.showOwner((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/findOwners" + "'", str5, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test482");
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
        java.lang.Integer int16 = owner0.getId();
        java.lang.Class<?> wildcardClass17 = owner0.getClass();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test483");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initCreationForm();
        java.lang.String str3 = ownerController1.initFindForm();
        java.lang.String str4 = ownerController1.initFindForm();
        java.lang.String str5 = ownerController1.initUpdateOwnerForm();
        java.lang.String str6 = ownerController1.initUpdateOwnerForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/findOwners" + "'", str3, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str5, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str6, "owners/createOrUpdateOwnerForm");
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test484");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        owner0.setAddress("owners/createOrUpdateOwnerForm");
        owner0.setId((java.lang.Integer) 0);
        owner0.setCity("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test485");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setFirstName("owners/findOwners");
        java.lang.Integer int11 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("owners/findOwners", false);
        owner0.setId((java.lang.Integer) (-1));
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test486");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        boolean boolean11 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!");
        owner0.setTelephone("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet18 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test487");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test488");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("");
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/findOwners", true);
        java.lang.String str12 = owner0.toString();
        java.lang.String str13 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test489");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getAddress();
        boolean boolean11 = owner0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test490");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        java.lang.Integer int11 = owner0.getId();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test491");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initUpdateOwnerForm();
        java.lang.String str3 = ownerController1.initCreationForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean6 = owner5.isNew();
        owner5.setTelephone("");
        java.lang.String str9 = owner5.getCity();
        org.springframework.validation.BindingResult bindingResult10 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = ownerController1.processCreationForm(owner5, bindingResult10, redirectAttributes11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str2, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test492");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initUpdateOwnerForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet("");
        boolean boolean14 = owner6.isNew();
        owner6.setId((java.lang.Integer) (-1));
        org.springframework.validation.BindingResult bindingResult17 = null;
        org.springframework.ui.Model model18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = ownerController1.processFindForm((int) 'a', owner6, bindingResult17, model18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str4, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test493");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.OwnerController ownerController1 = new org.springframework.samples.petclinic.owner.OwnerController(ownerRepository0);
        java.lang.String str2 = ownerController1.initFindForm();
        java.lang.String str3 = ownerController1.initUpdateOwnerForm();
        java.lang.String str4 = ownerController1.initFindForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("hi!", false);
        owner6.setCity("");
        java.lang.String str14 = owner6.getAddress();
        owner6.setLastName("");
        java.lang.String str17 = owner6.getTelephone();
        owner6.setTelephone("owners/findOwners");
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.ui.Model model21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = ownerController1.processFindForm((int) (short) -1, owner6, bindingResult20, model21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findByLastNameStartingWith(String, org.springframework.data.domain.Pageable)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "owners/findOwners" + "'", str2, "owners/findOwners");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "owners/createOrUpdateOwnerForm" + "'", str3, "owners/createOrUpdateOwnerForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "owners/findOwners" + "'", str4, "owners/findOwners");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test494");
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
            org.springframework.web.servlet.ModelAndView modelAndView12 = ownerController1.showOwner((int) (byte) 100);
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
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test495");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setFirstName("owners/createOrUpdateOwnerForm");
        owner0.setTelephone("hi!");
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test496");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        owner0.setLastName("owners/findOwners");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("owners/createOrUpdateOwnerForm");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/findOwners");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test497");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getCity();
        java.lang.String str10 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test498");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setTelephone("hi!");
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test499");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        java.lang.String str3 = owner0.getCity();
        owner0.setId((java.lang.Integer) 0);
        owner0.setLastName("owners/findOwners");
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OwnerControllerRandoopTest0.test500");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        owner0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("owners/createOrUpdateOwnerForm", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int14 = pet13.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet13);
    }
}

