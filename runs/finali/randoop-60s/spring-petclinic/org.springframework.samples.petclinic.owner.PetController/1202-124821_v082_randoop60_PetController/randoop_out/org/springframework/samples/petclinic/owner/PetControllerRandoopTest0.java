package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class PetControllerRandoopTest0 {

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
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test001");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.web.bind.WebDataBinder webDataBinder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test002");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.Owner owner3 = null;
        org.springframework.samples.petclinic.owner.Pet pet4 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int5 = pet4.getId();
        java.lang.Integer int6 = pet4.getId();
        org.springframework.validation.BindingResult bindingResult7 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = petController2.processUpdateForm(owner3, pet4, bindingResult7, redirectAttributes8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test003");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection3 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test004");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.Owner owner3 = null;
        org.springframework.samples.petclinic.owner.Pet pet4 = new org.springframework.samples.petclinic.owner.Pet();
        pet4.setName("hi!");
        java.lang.Integer int7 = pet4.getId();
        java.lang.String str8 = pet4.getName();
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = petController2.processCreationForm(owner3, pet4, bindingResult9, redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.getPet(String, boolean)\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test005");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet6 = petController2.findPet(1, (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test006");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner5 = petController2.findOwner((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test007");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = null;
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        pet5.setId((java.lang.Integer) 100);
        org.springframework.validation.BindingResult bindingResult8 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes9 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = petController2.processCreationForm(owner4, pet5, bindingResult8, redirectAttributes9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test008");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        java.lang.Class<?> wildcardClass4 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNull(petType3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test009");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass2 = localDate1.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(localDate1);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test010");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = null;
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int6 = pet5.getId();
        pet5.setId((java.lang.Integer) (-1));
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = petController2.processCreationForm(owner4, pet5, bindingResult9, redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test011");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner5 = petController2.findOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test012");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = null;
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int6 = pet5.getId();
        pet5.setName("");
        org.springframework.validation.BindingResult bindingResult9 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = petController2.processCreationForm(owner4, pet5, bindingResult9, redirectAttributes10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test013");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        java.lang.Integer int4 = pet0.getId();
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test014");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet5 = petController2.findPet((int) (byte) 1, (java.lang.Integer) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test015");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test016");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test017");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        java.lang.Class<?> wildcardClass4 = visitCollection3.getClass();
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test018");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection5 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test019");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.Class<?> wildcardClass3 = owner0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test020");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner4.getPet((java.lang.Integer) 10);
        java.lang.String str7 = owner4.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean9 = pet8.isNew();
        org.springframework.samples.petclinic.owner.PetType petType10 = pet8.getType();
        org.springframework.samples.petclinic.owner.PetType petType11 = pet8.getType();
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = petController2.processCreationForm(owner4, pet8, bindingResult12, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(petType10);
        org.junit.Assert.assertNull(petType11);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test021");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet7 = petController2.findPet((int) (short) 100, (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test022");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.Class<?> wildcardClass2 = owner0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test023");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test024");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.lang.Integer int9 = pet0.getId();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(int9);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test025");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = null;
        org.springframework.ui.ModelMap modelMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = petController2.initCreationForm(owner6, modelMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.addPet(org.springframework.samples.petclinic.owner.Pet)\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test026");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        java.lang.Class<?> wildcardClass2 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test027");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository3 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository4 = null;
        org.springframework.samples.petclinic.owner.PetController petController5 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository3, petTypeRepository4);
        java.lang.String str6 = petController5.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str8 = owner7.getAddress();
        owner7.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap11 = null;
        java.lang.String str12 = petController5.initCreationForm(owner7, modelMap11);
        owner7.setLastName("");
        java.lang.String str15 = owner7.toString();
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        pet16.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection19 = pet16.getVisits();
        java.lang.String str20 = pet16.toString();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = petController2.processUpdateForm(owner7, pet16, bindingResult21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdatePetForm" + "'", str12, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(visitCollection19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test028");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner5.getAddress();
        owner5.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner5.getPets();
        java.lang.String str12 = owner5.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean14 = pet13.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection15 = pet13.getVisits();
        pet13.setName("pets/createOrUpdatePetForm");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = petController2.processUpdateForm(owner5, pet13, bindingResult18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(visitCollection15);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test029");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.toString();
        java.lang.String str17 = owner8.getCity();
        org.springframework.samples.petclinic.owner.Pet pet18 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int19 = pet18.getId();
        java.lang.Integer int20 = pet18.getId();
        org.springframework.samples.petclinic.owner.PetType petType21 = pet18.getType();
        java.time.LocalDate localDate22 = pet18.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType23 = pet18.getType();
        org.springframework.validation.BindingResult bindingResult24 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes25 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = petController2.processUpdateForm(owner8, pet18, bindingResult24, redirectAttributes25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNull(petType21);
        org.junit.Assert.assertNull(localDate22);
        org.junit.Assert.assertNull(petType23);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test030");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("pets/createOrUpdatePetForm");
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test031");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        java.lang.Class<?> wildcardClass6 = visitCollection5.getClass();
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test032");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet6 = new org.springframework.samples.petclinic.owner.Pet();
        pet6.setId((java.lang.Integer) (-1));
        pet6.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.PetType petType11 = pet6.getType();
        org.springframework.samples.petclinic.owner.PetType petType12 = null;
        pet6.setType(petType12);
        java.lang.String str14 = pet6.toString();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = petController2.processCreationForm(owner3, pet6, bindingResult15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(petType11);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "<null>" + "'", str14, "<null>");
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test033");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection19 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test034");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner11 = petController2.findOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test035");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner12 = petController2.findOwner((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test036");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.web.bind.WebDataBinder webDataBinder10 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test037");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder11 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test038");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test039");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        pet0.setName("");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection6 = pet0.getVisits();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertNotNull(visitCollection6);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test040");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setCity("");
        java.lang.String str12 = owner4.getCity();
        org.springframework.samples.petclinic.owner.Visit visit14 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner4.addVisit((java.lang.Integer) 10, visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test041");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setLastName("hi!");
        java.lang.String str8 = owner5.toString();
        java.lang.String str9 = owner5.getTelephone();
        java.lang.String str10 = owner5.getCity();
        java.lang.String str11 = owner5.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet12 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean13 = pet12.isNew();
        java.lang.String str14 = pet12.getName();
        boolean boolean15 = pet12.isNew();
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = petController2.processUpdateForm(owner5, pet12, bindingResult16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test042");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Visit visit13 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner4.addVisit((java.lang.Integer) 0, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test043");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setAddress("<null>");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Visit visit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test044");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet21 = owner19.getPet((java.lang.Integer) 10);
        java.lang.String str22 = owner19.getAddress();
        owner19.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet26 = owner19.getPet((java.lang.Integer) 10);
        java.lang.String str27 = owner19.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList28 = owner19.getPets();
        org.springframework.samples.petclinic.owner.Pet pet29 = new org.springframework.samples.petclinic.owner.Pet();
        pet29.setId((java.lang.Integer) (-1));
        pet29.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.PetType petType34 = pet29.getType();
        org.springframework.samples.petclinic.owner.PetType petType35 = null;
        pet29.setType(petType35);
        java.lang.String str37 = pet29.toString();
        org.springframework.validation.BindingResult bindingResult38 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes39 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str40 = petController2.processUpdateForm(owner19, pet29, bindingResult38, redirectAttributes39);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(pet26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNotNull(petList28);
        org.junit.Assert.assertNull(petType34);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test045");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner6.getPet((java.lang.Integer) 10);
        java.lang.String str9 = owner6.getAddress();
        owner6.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        pet14.setName("hi!");
        java.lang.String str17 = pet14.toString();
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = petController2.processCreationForm(owner6, pet14, bindingResult18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test046");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner10.getPet("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int16 = pet15.getId();
        pet15.setName("");
        java.time.LocalDate localDate19 = pet15.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection20 = pet15.getVisits();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = petController2.processCreationForm(owner10, pet15, bindingResult21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(localDate19);
        org.junit.Assert.assertNotNull(visitCollection20);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test047");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner7 = petController2.findOwner((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test048");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = petType3.toString();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(petType3);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test049");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder11 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test050");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNull(localDate3);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test051");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner4 = petController2.findOwner((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test052");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertNull(localDate6);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test053");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test054");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.Class<?> wildcardClass10 = owner5.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test055");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner4.getPets();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList14);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test056");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet13 = petController2.findPet((int) '4', (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test057");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test058");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getLastName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test059");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet5 = petController2.findPet((-1), (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test060");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean9 = pet8.isNew();
        org.springframework.samples.petclinic.owner.PetType petType10 = pet8.getType();
        org.springframework.samples.petclinic.owner.PetType petType11 = pet8.getType();
        owner0.addPet(pet8);
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str15 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(petType10);
        org.junit.Assert.assertNull(petType11);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test061");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        owner19.setLastName("hi!");
        java.lang.String str22 = owner19.toString();
        java.lang.String str23 = owner19.getTelephone();
        java.lang.String str24 = owner19.getCity();
        java.lang.String str25 = owner19.getAddress();
        owner19.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet28 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean29 = pet28.isNew();
        java.lang.String str30 = pet28.getName();
        java.lang.String str31 = pet28.getName();
        pet28.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit34 = null;
        pet28.addVisit(visit34);
        java.time.LocalDate localDate36 = pet28.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType37 = null;
        pet28.setType(petType37);
        java.time.LocalDate localDate39 = null;
        pet28.setBirthDate(localDate39);
        org.springframework.validation.BindingResult bindingResult41 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes42 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str43 = petController2.processUpdateForm(owner19, pet28, bindingResult41, redirectAttributes42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNull(localDate36);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test062");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.toString();
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner4.addVisit((java.lang.Integer) 0, visit16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test063");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection9 = pet0.getVisits();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNotNull(visitCollection9);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test064");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("hi!");
        java.lang.String str9 = owner6.toString();
        java.lang.String str10 = owner6.getTelephone();
        java.lang.String str11 = owner6.getCity();
        java.lang.String str12 = owner6.getAddress();
        owner6.setAddress("<null>");
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setId((java.lang.Integer) 100);
        boolean boolean18 = pet15.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection19 = pet15.getVisits();
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = petController2.processCreationForm(owner6, pet15, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(visitCollection19);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test065");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet8 = petController2.findPet(0, (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test066");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        boolean boolean3 = pet0.isNew();
        java.lang.String str4 = pet0.getName();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test067");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setLastName("hi!");
        java.lang.String str6 = owner3.toString();
        java.lang.String str7 = owner3.getTelephone();
        java.lang.String str8 = owner3.getCity();
        java.lang.String str9 = owner3.getAddress();
        owner3.setAddress("<null>");
        org.springframework.samples.petclinic.owner.Pet pet12 = new org.springframework.samples.petclinic.owner.Pet();
        pet12.setId((java.lang.Integer) 100);
        boolean boolean15 = pet12.isNew();
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        pet12.addVisit(visit16);
        pet12.setName("<null>");
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = petController2.processCreationForm(owner3, pet12, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test068");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.getCity();
        java.lang.Class<?> wildcardClass13 = owner4.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test069");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.toString();
        java.lang.String str15 = owner4.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test070");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet7 = petController2.findPet((int) (short) 0, (java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test071");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        boolean boolean5 = pet0.isNew();
        boolean boolean6 = pet0.isNew();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test072");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", false);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test073");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        owner19.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList23 = owner19.getPets();
        java.lang.String str24 = owner19.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet25 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int26 = pet25.getId();
        org.springframework.samples.petclinic.owner.PetType petType27 = pet25.getType();
        org.springframework.validation.BindingResult bindingResult28 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes29 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = petController2.processUpdateForm(owner19, pet25, bindingResult28, redirectAttributes29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(petList23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "hi!" + "'", str24, "hi!");
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(petType27);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test074");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner11 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str12 = owner11.getAddress();
        owner11.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner11.getPets();
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean17 = pet16.isNew();
        java.lang.String str18 = pet16.getName();
        java.lang.String str19 = pet16.getName();
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = petController2.processCreationForm(owner11, pet16, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(petList15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test075");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        owner0.setCity("<null>");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test076");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection7 = pet0.getVisits();
        java.lang.Class<?> wildcardClass8 = visitCollection7.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(localDate6);
        org.junit.Assert.assertNotNull(visitCollection7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test077");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository19 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository20 = null;
        org.springframework.samples.petclinic.owner.PetController petController21 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository19, petTypeRepository20);
        java.lang.String str22 = petController21.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner23 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str24 = owner23.getAddress();
        owner23.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap27 = null;
        java.lang.String str28 = petController21.initCreationForm(owner23, modelMap27);
        owner23.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet32 = owner23.getPet((java.lang.Integer) 10);
        java.lang.String str33 = owner23.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet35 = owner23.getPet("<null>");
        org.springframework.samples.petclinic.owner.Pet pet36 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.String str37 = pet36.toString();
        org.springframework.validation.BindingResult bindingResult38 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes39 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str40 = petController2.processCreationForm(owner23, pet36, bindingResult38, redirectAttributes39);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "pets/createOrUpdatePetForm" + "'", str22, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "pets/createOrUpdatePetForm" + "'", str28, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet32);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "<null>" + "'", str37, "<null>");
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test078");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("<null>");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass8 = pet7.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test079");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = owner8.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test080");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        owner0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test081");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        // The following exception was thrown during execution in test generation
        try {
            petType3.setId((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(petType3);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test082");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        org.springframework.samples.petclinic.owner.Owner owner32 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str33 = owner32.toString();
        org.springframework.samples.petclinic.owner.Pet pet35 = owner32.getPet("hi!");
        java.lang.String str36 = owner32.getCity();
        owner32.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet39 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean40 = pet39.isNew();
        org.springframework.samples.petclinic.owner.PetType petType41 = pet39.getType();
        java.time.LocalDate localDate42 = null;
        pet39.setBirthDate(localDate42);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection44 = pet39.getVisits();
        org.springframework.validation.BindingResult bindingResult45 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes46 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str47 = petController2.processUpdateForm(owner32, pet39, bindingResult45, redirectAttributes46);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNull(petType41);
        org.junit.Assert.assertNotNull(visitCollection44);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test083");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner11 = petController2.findOwner((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test084");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.String str3 = pet0.getName();
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test085");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test086");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test087");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test088");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        owner8.setCity("pets/createOrUpdatePetForm");
        java.lang.String str18 = owner8.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet19 = new org.springframework.samples.petclinic.owner.Pet();
        pet19.setName("hi!");
        java.time.LocalDate localDate22 = pet19.getBirthDate();
        java.time.LocalDate localDate23 = null;
        pet19.setBirthDate(localDate23);
        org.springframework.samples.petclinic.owner.PetType petType25 = null;
        pet19.setType(petType25);
        java.lang.String str27 = pet19.toString();
        org.springframework.validation.BindingResult bindingResult28 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes29 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = petController2.processCreationForm(owner8, pet19, bindingResult28, redirectAttributes29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(localDate22);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi!" + "'", str27, "hi!");
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test089");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getLastName();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test090");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test091");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getAddress();
        owner10.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        java.lang.String str15 = owner10.toString();
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        pet16.setId((java.lang.Integer) (-1));
        pet16.setId((java.lang.Integer) 0);
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = petController2.processUpdateForm(owner10, pet16, bindingResult21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test092");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setLastName("hi!");
        java.lang.String str8 = owner5.toString();
        java.lang.String str9 = owner5.getTelephone();
        java.lang.String str10 = owner5.getCity();
        owner5.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int14 = pet13.getId();
        pet13.setName("");
        org.springframework.samples.petclinic.owner.Visit visit17 = null;
        pet13.addVisit(visit17);
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = petController2.processUpdateForm(owner5, pet13, bindingResult19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(int14);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test093");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.String str3 = owner0.getCity();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test094");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList3 = owner0.getPets();
        org.junit.Assert.assertNotNull(petList3);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test095");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("<null>");
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test096");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.time.LocalDate localDate2 = pet0.getBirthDate();
        pet0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(localDate2);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test097");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Class<?> wildcardClass7 = petList6.getClass();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test098");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner4.getPet((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test099");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        boolean boolean5 = pet0.isNew();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        java.lang.Class<?> wildcardClass8 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test100");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        owner0.setTelephone("<null>");
        owner0.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Pet pet10 = new org.springframework.samples.petclinic.owner.Pet();
        pet10.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.PetType petType13 = pet10.getType();
        owner0.addPet(pet10);
        org.junit.Assert.assertNull(petType13);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test101");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection7 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test102");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.time.LocalDate localDate9 = pet0.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection10 = pet0.getVisits();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(localDate9);
        org.junit.Assert.assertNotNull(visitCollection10);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test103");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner11 = new org.springframework.samples.petclinic.owner.Owner();
        owner11.setLastName("hi!");
        java.lang.String str14 = owner11.toString();
        java.lang.String str15 = owner11.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int17 = pet16.getId();
        pet16.setName("");
        java.time.LocalDate localDate20 = pet16.getBirthDate();
        boolean boolean21 = pet16.isNew();
        java.time.LocalDate localDate22 = null;
        pet16.setBirthDate(localDate22);
        org.springframework.validation.BindingResult bindingResult24 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes25 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = petController2.processCreationForm(owner11, pet16, bindingResult24, redirectAttributes25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(localDate20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test104");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test105");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str6 = owner5.getAddress();
        java.lang.String str7 = owner5.getTelephone();
        java.lang.String str8 = owner5.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet9 = new org.springframework.samples.petclinic.owner.Pet();
        pet9.setName("hi!");
        java.time.LocalDate localDate12 = pet9.getBirthDate();
        java.time.LocalDate localDate13 = null;
        pet9.setBirthDate(localDate13);
        org.springframework.samples.petclinic.owner.PetType petType15 = null;
        pet9.setType(petType15);
        java.lang.String str17 = pet9.toString();
        owner5.addPet(pet9);
        owner0.addPet(pet9);
        java.lang.Integer int20 = pet9.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(localDate12);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(int20);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test106");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean15 = pet14.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection16 = pet14.getVisits();
        pet14.setName("pets/createOrUpdatePetForm");
        owner4.addPet(pet14);
        java.time.LocalDate localDate20 = pet14.getBirthDate();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(visitCollection16);
        org.junit.Assert.assertNull(localDate20);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test107");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test108");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 0);
        owner4.setLastName("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test109");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        boolean boolean6 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        org.springframework.samples.petclinic.owner.PetType petType17 = pet15.getType();
        org.springframework.samples.petclinic.owner.PetType petType18 = pet15.getType();
        owner7.addPet(pet15);
        owner0.addPet(pet15);
        org.springframework.samples.petclinic.owner.Visit visit22 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(petType17);
        org.junit.Assert.assertNull(petType18);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test110");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit3 = null;
        pet0.addVisit(visit3);
        java.lang.String str5 = pet0.toString();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test111");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNotNull(petList4);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test112");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet("");
        java.lang.String str15 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test113");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet9 = petController2.findPet((int) (short) -1, (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test114");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setAddress("pets/createOrUpdatePetForm");
        owner4.setAddress("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test115");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList4);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test116");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection10 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test117");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection2 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(visitCollection2);
        org.junit.Assert.assertNotNull(visitCollection3);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test118");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("<null>");
        pet0.setName("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test119");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.web.bind.WebDataBinder webDataBinder10 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test120");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        owner8.setFirstName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test121");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setTelephone("hi!");
        java.lang.String str7 = owner4.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner4.getPets();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner4.getPet("<null>", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean13 = pet12.isNew();
        java.lang.Integer int14 = pet12.getId();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = petController2.processCreationForm(owner4, pet12, bindingResult15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(petList8);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(int14);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test122");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner23 = petController2.findOwner((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test123");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setTelephone("<null>");
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean15 = pet14.isNew();
        java.lang.String str16 = pet14.getName();
        java.lang.String str17 = pet14.getName();
        pet14.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit20 = null;
        pet14.addVisit(visit20);
        java.time.LocalDate localDate22 = pet14.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType23 = null;
        pet14.setType(petType23);
        java.time.LocalDate localDate25 = null;
        pet14.setBirthDate(localDate25);
        owner4.addPet(pet14);
        owner4.setLastName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(localDate22);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test124");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection4 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test125");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        owner0.setTelephone("<null>");
        owner0.setLastName("hi!");
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test126");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository11 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository12 = null;
        org.springframework.samples.petclinic.owner.PetController petController13 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository11, petTypeRepository12);
        java.lang.String str14 = petController13.initUpdateForm();
        java.lang.String str15 = petController13.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner16 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet18 = owner16.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap19 = null;
        java.lang.String str20 = petController13.initCreationForm(owner16, modelMap19);
        java.lang.String str21 = owner16.getFirstName();
        owner16.setFirstName("<null>");
        boolean boolean24 = owner16.isNew();
        owner16.setAddress("<null>");
        org.springframework.samples.petclinic.owner.Owner owner27 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str28 = owner27.getAddress();
        java.lang.String str29 = owner27.getTelephone();
        java.lang.String str30 = owner27.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet31 = new org.springframework.samples.petclinic.owner.Pet();
        pet31.setName("hi!");
        java.time.LocalDate localDate34 = pet31.getBirthDate();
        java.time.LocalDate localDate35 = null;
        pet31.setBirthDate(localDate35);
        org.springframework.samples.petclinic.owner.PetType petType37 = null;
        pet31.setType(petType37);
        java.lang.String str39 = pet31.toString();
        owner27.addPet(pet31);
        java.time.LocalDate localDate41 = pet31.getBirthDate();
        org.springframework.validation.BindingResult bindingResult42 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes43 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str44 = petController2.processCreationForm(owner16, pet31, bindingResult42, redirectAttributes43);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdatePetForm" + "'", str14, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "pets/createOrUpdatePetForm" + "'", str15, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet18);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "pets/createOrUpdatePetForm" + "'", str20, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(localDate34);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "hi!" + "'", str39, "hi!");
        org.junit.Assert.assertNull(localDate41);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test127");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.web.bind.WebDataBinder webDataBinder22 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test128");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("<null>");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test129");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        pet0.setName("");
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test130");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.toString();
        owner4.setFirstName("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner4.getPets();
        org.springframework.samples.petclinic.owner.Pet pet18 = null;
        owner4.addPet(pet18);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList17);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test131");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        boolean boolean5 = owner0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test132");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.String str3 = pet0.getName();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test133");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setCity("hi!");
        java.lang.Class<?> wildcardClass17 = owner4.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test134");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.web.bind.WebDataBinder webDataBinder19 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test135");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.time.LocalDate localDate5 = pet0.getBirthDate();
        java.lang.Integer int6 = pet0.getId();
        boolean boolean7 = pet0.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(localDate5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test136");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("<null>");
        java.lang.String str8 = owner0.getAddress();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test137");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet0.addVisit(visit8);
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test138");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 10);
        // The following exception was thrown during execution in test generation
        try {
            pet9.setId((java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test139");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.String str3 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet4 = new org.springframework.samples.petclinic.owner.Pet();
        pet4.setName("hi!");
        java.time.LocalDate localDate7 = pet4.getBirthDate();
        java.time.LocalDate localDate8 = null;
        pet4.setBirthDate(localDate8);
        org.springframework.samples.petclinic.owner.PetType petType10 = null;
        pet4.setType(petType10);
        java.lang.String str12 = pet4.toString();
        owner0.addPet(pet4);
        org.springframework.samples.petclinic.owner.PetType petType14 = null;
        pet4.setType(petType14);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate7);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test140");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType9 = null;
        pet0.setType(petType9);
        java.time.LocalDate localDate11 = null;
        pet0.setBirthDate(localDate11);
        java.lang.Integer int13 = pet0.getId();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test141");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet6 = petController2.findPet((int) ' ', (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test142");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = null;
        org.springframework.ui.ModelMap modelMap11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = petController2.initCreationForm(owner10, modelMap11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.addPet(org.springframework.samples.petclinic.owner.Pet)\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test143");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("<null>");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test144");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        pet0.setName("");
        java.time.LocalDate localDate8 = null;
        pet0.setBirthDate(localDate8);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test145");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("<null>");
        java.lang.String str10 = owner0.toString();
        owner0.setLastName("");
        java.lang.String str13 = owner0.getCity();
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test146");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("<null>");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test147");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate8);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test148");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        boolean boolean5 = pet0.isNew();
        boolean boolean6 = pet0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test149");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository5 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetController petController7 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository5, petTypeRepository6);
        java.lang.String str8 = petController7.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository9 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository10 = null;
        org.springframework.samples.petclinic.owner.PetController petController11 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository9, petTypeRepository10);
        java.lang.String str12 = petController11.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner13 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str14 = owner13.getAddress();
        owner13.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController11.initCreationForm(owner13, modelMap17);
        owner13.setLastName("");
        java.lang.String str21 = owner13.getCity();
        org.springframework.ui.ModelMap modelMap22 = null;
        java.lang.String str23 = petController7.initCreationForm(owner13, modelMap22);
        org.springframework.samples.petclinic.owner.Owner owner24 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap25 = null;
        java.lang.String str26 = petController7.initCreationForm(owner24, modelMap25);
        org.springframework.samples.petclinic.owner.Pet pet27 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean28 = pet27.isNew();
        java.lang.String str29 = pet27.getName();
        java.lang.String str30 = pet27.getName();
        java.lang.Integer int31 = pet27.getId();
        org.springframework.validation.BindingResult bindingResult32 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes33 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str34 = petController2.processCreationForm(owner24, pet27, bindingResult32, redirectAttributes33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdatePetForm" + "'", str8, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdatePetForm" + "'", str12, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "pets/createOrUpdatePetForm" + "'", str26, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(int31);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test150");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner8 = petController2.findOwner((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test151");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getCity();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test152");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        pet0.addVisit(visit5);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test153");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection32 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test154");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test155");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        org.springframework.web.bind.WebDataBinder webDataBinder32 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test156");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection2 = pet0.getVisits();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(visitCollection2);
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test157");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getAddress();
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test158");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet12 = petController2.findPet((int) (byte) 10, (java.lang.Integer) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test159");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        org.springframework.samples.petclinic.owner.Owner owner26 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet28 = owner26.getPet((java.lang.Integer) 10);
        java.lang.String str29 = owner26.getAddress();
        owner26.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet33 = owner26.getPet((java.lang.Integer) 10);
        java.lang.String str34 = owner26.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList35 = owner26.getPets();
        owner26.setFirstName("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList38 = owner26.getPets();
        org.springframework.samples.petclinic.owner.Pet pet39 = new org.springframework.samples.petclinic.owner.Pet();
        pet39.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection42 = pet39.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection43 = pet39.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection44 = pet39.getVisits();
        java.lang.Integer int45 = pet39.getId();
        org.springframework.validation.BindingResult bindingResult46 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes47 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str48 = petController2.processUpdateForm(owner26, pet39, bindingResult46, redirectAttributes47);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(pet33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(petList35);
        org.junit.Assert.assertNotNull(petList38);
        org.junit.Assert.assertNotNull(visitCollection42);
        org.junit.Assert.assertNotNull(visitCollection43);
        org.junit.Assert.assertNotNull(visitCollection44);
        org.junit.Assert.assertNull(int45);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test160");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.web.bind.WebDataBinder webDataBinder19 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test161");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet21 = owner19.getPet((java.lang.Integer) 10);
        java.lang.String str22 = owner19.getAddress();
        owner19.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet26 = owner19.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet27 = new org.springframework.samples.petclinic.owner.Pet();
        pet27.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection30 = pet27.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection31 = pet27.getVisits();
        org.springframework.validation.BindingResult bindingResult32 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes33 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str34 = petController2.processCreationForm(owner19, pet27, bindingResult32, redirectAttributes33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(pet26);
        org.junit.Assert.assertNotNull(visitCollection30);
        org.junit.Assert.assertNotNull(visitCollection31);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test162");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getAddress();
        owner10.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        java.lang.String str15 = owner10.toString();
        owner10.setLastName("pets/createOrUpdatePetForm");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController2.initCreationForm(owner10, modelMap18);
        org.springframework.samples.petclinic.owner.Owner owner20 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet22 = owner20.getPet((java.lang.Integer) 10);
        java.lang.String str23 = owner20.getAddress();
        owner20.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet27 = owner20.getPet((java.lang.Integer) 10);
        owner20.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet30 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int31 = pet30.getId();
        java.lang.Integer int32 = pet30.getId();
        org.springframework.samples.petclinic.owner.PetType petType33 = pet30.getType();
        java.time.LocalDate localDate34 = pet30.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType35 = pet30.getType();
        java.time.LocalDate localDate36 = pet30.getBirthDate();
        org.springframework.validation.BindingResult bindingResult37 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes38 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str39 = petController2.processCreationForm(owner20, pet30, bindingResult37, redirectAttributes38);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet22);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertNull(int31);
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertNull(petType33);
        org.junit.Assert.assertNull(localDate34);
        org.junit.Assert.assertNull(petType35);
        org.junit.Assert.assertNull(localDate36);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test163");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        owner0.setFirstName("hi!");
        owner0.setLastName("<null>");
        java.lang.String str14 = owner0.getCity();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test164");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test165");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.toString();
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test166");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder12 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test167");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.web.bind.WebDataBinder webDataBinder22 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test168");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        pet0.addVisit(visit5);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test169");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        org.springframework.web.bind.WebDataBinder webDataBinder26 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test170");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.web.bind.WebDataBinder webDataBinder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test171");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet24 = petController2.findPet((int) '4', (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test172");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test173");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet6 = petController2.findPet(0, (java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test174");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder20 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test175");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet34 = petController2.findPet((int) (short) 1, (java.lang.Integer) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test176");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str6 = owner5.getAddress();
        java.lang.String str7 = owner5.getTelephone();
        java.lang.String str8 = owner5.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet9 = new org.springframework.samples.petclinic.owner.Pet();
        pet9.setName("hi!");
        java.time.LocalDate localDate12 = pet9.getBirthDate();
        java.time.LocalDate localDate13 = null;
        pet9.setBirthDate(localDate13);
        org.springframework.samples.petclinic.owner.PetType petType15 = null;
        pet9.setType(petType15);
        java.lang.String str17 = pet9.toString();
        owner5.addPet(pet9);
        owner0.addPet(pet9);
        owner0.setCity("<null>");
        java.lang.String str22 = owner0.getTelephone();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(localDate12);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test177");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test178");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdatePetForm", true);
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test179");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner27 = petController2.findOwner((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test180");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 10);
        java.lang.String str14 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test181");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setLastName("hi!");
        java.lang.String str13 = owner10.toString();
        java.lang.String str14 = owner10.toString();
        owner10.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet17 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean18 = pet17.isNew();
        java.lang.String str19 = pet17.getName();
        java.time.LocalDate localDate20 = null;
        pet17.setBirthDate(localDate20);
        boolean boolean22 = pet17.isNew();
        java.time.LocalDate localDate23 = null;
        pet17.setBirthDate(localDate23);
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = petController2.processCreationForm(owner10, pet17, bindingResult25, redirectAttributes26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test182");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getFirstName();
        owner5.setFirstName("<null>");
        boolean boolean13 = owner5.isNew();
        owner5.setAddress("<null>");
        java.lang.Class<?> wildcardClass16 = owner5.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test183");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder20 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test184");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        java.time.LocalDate localDate5 = pet0.getBirthDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertNull(localDate5);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test185");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection12 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test186");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        java.lang.String str8 = owner0.getCity();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test187");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test188");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet14 = petController2.findPet((int) (byte) -1, (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test189");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", true);
        owner0.setTelephone("");
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test190");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = petController2.findOwner((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test191");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository3 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository4 = null;
        org.springframework.samples.petclinic.owner.PetController petController5 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository3, petTypeRepository4);
        java.lang.String str6 = petController5.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str8 = owner7.getAddress();
        owner7.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap11 = null;
        java.lang.String str12 = petController5.initCreationForm(owner7, modelMap11);
        owner7.setLastName("");
        java.lang.String str15 = owner7.toString();
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        pet16.setId((java.lang.Integer) (-1));
        pet16.setId((java.lang.Integer) 0);
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = petController2.processUpdateForm(owner7, pet16, bindingResult21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdatePetForm" + "'", str12, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test192");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        java.lang.String str12 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner13 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str14 = owner13.toString();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner13.getPet("hi!");
        java.lang.String str17 = owner13.getCity();
        boolean boolean18 = owner13.isNew();
        owner13.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet21 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int22 = pet21.getId();
        java.lang.Integer int23 = pet21.getId();
        java.lang.Integer int24 = pet21.getId();
        java.lang.Integer int25 = pet21.getId();
        pet21.setId((java.lang.Integer) 10);
        org.springframework.validation.BindingResult bindingResult28 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes29 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = petController2.processCreationForm(owner13, pet21, bindingResult28, redirectAttributes29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdatePetForm" + "'", str12, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(int25);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test193");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType9 = null;
        pet0.setType(petType9);
        java.time.LocalDate localDate11 = null;
        pet0.setBirthDate(localDate11);
        java.lang.String str13 = pet0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "<null>" + "'", str13, "<null>");
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test194");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getAddress();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test195");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test196");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.lang.String str6 = pet0.getName();
        java.time.LocalDate localDate7 = null;
        pet0.setBirthDate(localDate7);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test197");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        owner0.setCity("pets/createOrUpdatePetForm");
        java.lang.String str10 = owner0.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test198");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("<null>");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test199");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setLastName("");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test200");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 0);
        java.lang.String str14 = owner4.getTelephone();
        owner4.setId((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test201");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getCity();
        org.springframework.samples.petclinic.owner.Pet pet15 = owner4.getPet("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test202");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Visit visit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test203");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.toString();
        owner4.setFirstName("pets/createOrUpdatePetForm");
        java.lang.String str17 = owner4.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test204");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet24 = petController2.findPet((int) (byte) -1, (java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test205");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        org.springframework.web.bind.WebDataBinder webDataBinder26 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test206");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        owner0.setCity("<null>");
        java.lang.String str6 = owner0.getCity();
        owner0.setLastName("");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test207");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test208");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        org.springframework.samples.petclinic.owner.PetType petType4 = pet0.getType();
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertNull(petType4);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test209");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        java.lang.Class<?> wildcardClass6 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test210");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner20 = new org.springframework.samples.petclinic.owner.Owner();
        owner20.setLastName("hi!");
        java.lang.String str23 = owner20.getAddress();
        owner20.setTelephone("");
        org.springframework.ui.ModelMap modelMap26 = null;
        java.lang.String str27 = petController2.initCreationForm(owner20, modelMap26);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "pets/createOrUpdatePetForm" + "'", str27, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test211");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner36 = petController2.findOwner((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test212");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getTelephone();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test213");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", true);
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test214");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.PetType petType15 = pet8.getType();
        java.lang.String str16 = pet8.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test215");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        java.lang.String str6 = owner0.toString();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test216");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        // The following exception was thrown during execution in test generation
        try {
            petType3.setName("<null>");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(petType3);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test217");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        java.lang.String str15 = owner0.getCity();
        java.lang.Class<?> wildcardClass16 = owner0.getClass();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test218");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.Integer int3 = pet0.getId();
        boolean boolean4 = pet0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test219");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getAddress();
        owner10.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        java.lang.String str15 = owner10.toString();
        owner10.setLastName("pets/createOrUpdatePetForm");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController2.initCreationForm(owner10, modelMap18);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet22 = petController2.findPet((int) ' ', (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test220");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getCity();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test221");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("<null>", false);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test222");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.PetType petType15 = pet8.getType();
        java.time.LocalDate localDate16 = null;
        pet8.setBirthDate(localDate16);
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNull(petType15);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test223");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet0.addVisit(visit8);
        org.springframework.samples.petclinic.owner.PetType petType10 = null;
        pet0.setType(petType10);
        org.junit.Assert.assertNull(localDate3);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test224");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository22 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository23 = null;
        org.springframework.samples.petclinic.owner.PetController petController24 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository22, petTypeRepository23);
        java.lang.String str25 = petController24.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner26 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str27 = owner26.getAddress();
        owner26.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController24.initCreationForm(owner26, modelMap30);
        owner26.setLastName("");
        owner26.setCity("pets/createOrUpdatePetForm");
        java.lang.String str36 = owner26.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet37 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int38 = pet37.getId();
        java.lang.Integer int39 = pet37.getId();
        java.lang.Integer int40 = pet37.getId();
        java.lang.Integer int41 = pet37.getId();
        pet37.setId((java.lang.Integer) 10);
        org.springframework.validation.BindingResult bindingResult44 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes45 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str46 = petController2.processCreationForm(owner26, pet37, bindingResult44, redirectAttributes45);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNull(int38);
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertNull(int40);
        org.junit.Assert.assertNull(int41);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test225");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str6 = owner0.getCity();
        owner0.setFirstName("<null>");
        java.lang.String str9 = owner0.getLastName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test226");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str12 = owner6.toString();
        owner6.setTelephone("<null>");
        owner6.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner6, modelMap17);
        org.springframework.web.bind.WebDataBinder webDataBinder19 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test227");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        org.springframework.samples.petclinic.owner.Owner owner36 = null;
        org.springframework.samples.petclinic.owner.Pet pet37 = new org.springframework.samples.petclinic.owner.Pet();
        pet37.setName("hi!");
        java.time.LocalDate localDate40 = pet37.getBirthDate();
        org.springframework.validation.BindingResult bindingResult41 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes42 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str43 = petController2.processCreationForm(owner36, pet37, bindingResult41, redirectAttributes42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.getPet(String, boolean)\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(localDate40);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test228");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setCity("hi!");
        java.lang.String str17 = owner4.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test229");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet22 = owner19.getPet("pets/createOrUpdatePetForm");
        java.lang.String str23 = owner19.getTelephone();
        owner19.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Owner owner26 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet28 = owner26.getPet((java.lang.Integer) 10);
        java.lang.String str29 = owner26.getAddress();
        owner26.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList32 = owner26.getPets();
        java.lang.String str33 = owner26.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet34 = new org.springframework.samples.petclinic.owner.Pet();
        pet34.setName("hi!");
        java.lang.String str37 = pet34.toString();
        java.lang.String str38 = pet34.toString();
        java.lang.Integer int39 = pet34.getId();
        owner26.addPet(pet34);
        java.lang.String str41 = pet34.getName();
        owner19.addPet(pet34);
        org.springframework.samples.petclinic.owner.Pet pet43 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int44 = pet43.getId();
        pet43.setName("");
        java.time.LocalDate localDate47 = pet43.getBirthDate();
        pet43.setName("pets/createOrUpdatePetForm");
        java.lang.String str50 = pet43.getName();
        org.springframework.validation.BindingResult bindingResult51 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes52 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str53 = petController2.processCreationForm(owner19, pet43, bindingResult51, redirectAttributes52);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(pet22);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(pet28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNotNull(petList32);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
        org.junit.Assert.assertNull(int39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "hi!" + "'", str41, "hi!");
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertNull(localDate47);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "pets/createOrUpdatePetForm" + "'", str50, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test230");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType2 = null;
        pet0.setType(petType2);
        org.junit.Assert.assertNull(localDate1);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test231");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        java.lang.String str26 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository27 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository28 = null;
        org.springframework.samples.petclinic.owner.PetController petController29 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository27, petTypeRepository28);
        java.lang.String str30 = petController29.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner31 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str32 = owner31.getAddress();
        owner31.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap35 = null;
        java.lang.String str36 = petController29.initCreationForm(owner31, modelMap35);
        owner31.setLastName("");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository39 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository40 = null;
        org.springframework.samples.petclinic.owner.PetController petController41 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository39, petTypeRepository40);
        java.lang.String str42 = petController41.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner43 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str44 = owner43.getAddress();
        owner43.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap47 = null;
        java.lang.String str48 = petController41.initCreationForm(owner43, modelMap47);
        owner43.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet52 = owner43.getPet((java.lang.Integer) 10);
        java.lang.String str53 = owner43.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet54 = new org.springframework.samples.petclinic.owner.Pet();
        pet54.setId((java.lang.Integer) (-1));
        pet54.setId((java.lang.Integer) 0);
        pet54.setName("hi!");
        owner43.addPet(pet54);
        org.springframework.validation.BindingResult bindingResult62 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes63 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str64 = petController2.processCreationForm(owner31, pet54, bindingResult62, redirectAttributes63);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "pets/createOrUpdatePetForm" + "'", str26, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "pets/createOrUpdatePetForm" + "'", str30, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdatePetForm" + "'", str42, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "pets/createOrUpdatePetForm" + "'", str48, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet52);
        org.junit.Assert.assertNull(str53);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test232");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        boolean boolean6 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        org.springframework.samples.petclinic.owner.PetType petType17 = pet15.getType();
        org.springframework.samples.petclinic.owner.PetType petType18 = pet15.getType();
        owner7.addPet(pet15);
        owner0.addPet(pet15);
        java.time.LocalDate localDate21 = pet15.getBirthDate();
        java.lang.String str22 = pet15.getName();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(petType17);
        org.junit.Assert.assertNull(petType18);
        org.junit.Assert.assertNull(localDate21);
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test233");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner4.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet18 = owner4.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test234");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getAddress();
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test235");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        java.lang.String str4 = pet0.toString();
        java.time.LocalDate localDate5 = pet0.getBirthDate();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        pet0.setName("hi!");
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(localDate5);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test236");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        boolean boolean5 = pet0.isNew();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection8 = pet0.getVisits();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(visitCollection8);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test237");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner5.getPet("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test238");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner5.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test239");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner12 = null;
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate14 = pet13.getBirthDate();
        pet13.setName("<null>");
        org.springframework.samples.petclinic.owner.Visit visit17 = null;
        pet13.addVisit(visit17);
        org.springframework.validation.BindingResult bindingResult19 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = petController2.processUpdateForm(owner12, pet13, bindingResult19, redirectAttributes20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.Owner.getPet(String, boolean)\" because \"owner\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(localDate14);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test240");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getAddress();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test241");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "<null>" + "'", str3, "<null>");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test242");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        java.lang.String str13 = owner7.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean15 = pet14.isNew();
        pet14.setName("");
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = petController2.processCreationForm(owner7, pet14, bindingResult18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test243");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner20 = new org.springframework.samples.petclinic.owner.Owner();
        owner20.setLastName("hi!");
        java.lang.String str23 = owner20.toString();
        java.lang.String str24 = owner20.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet25 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean26 = pet25.isNew();
        java.lang.String str27 = pet25.getName();
        java.lang.String str28 = pet25.getName();
        java.lang.Integer int29 = pet25.getId();
        java.time.LocalDate localDate30 = pet25.getBirthDate();
        org.springframework.validation.BindingResult bindingResult31 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes32 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str33 = petController2.processUpdateForm(owner20, pet25, bindingResult31, redirectAttributes32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(int29);
        org.junit.Assert.assertNull(localDate30);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test244");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        java.lang.String str5 = owner0.getAddress();
        owner0.setAddress("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test245");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.Integer int3 = pet0.getId();
        java.lang.Integer int4 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        java.lang.String str6 = pet0.toString();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(petType5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test246");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        java.lang.String str5 = pet0.toString();
        java.lang.String str6 = pet0.getName();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test247");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        java.lang.String str5 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test248");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getFirstName();
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test249");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(pet4);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test250");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner12 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner12.getPet((java.lang.Integer) 10);
        java.lang.String str15 = owner12.getAddress();
        owner12.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner12.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner12, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner23 = petController2.findOwner((int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test251");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getFirstName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test252");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.lang.Integer int5 = pet0.getId();
        java.lang.Integer int6 = pet0.getId();
        pet0.setName("");
        java.lang.String str9 = pet0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test253");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        pet14.setName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit17 = null;
        pet14.addVisit(visit17);
        java.lang.String str19 = pet14.getName();
        owner4.addPet(pet14);
        java.lang.String str21 = pet14.toString();
        java.time.LocalDate localDate22 = pet14.getBirthDate();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertNull(localDate22);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test254");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test255");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.lang.Class<?> wildcardClass9 = pet0.getClass();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test256");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        pet0.setName("");
        java.time.LocalDate localDate7 = null;
        pet0.setBirthDate(localDate7);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test257");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str5 = owner0.getTelephone();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test258");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        pet5.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet5.addVisit(visit8);
        owner0.addPet(pet5);
        java.lang.String str11 = pet5.toString();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test259");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getAddress();
        owner10.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        java.lang.String str15 = owner10.toString();
        owner10.setLastName("pets/createOrUpdatePetForm");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController2.initCreationForm(owner10, modelMap18);
        org.springframework.samples.petclinic.owner.Pet pet21 = owner10.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet21);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test260");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection7 = pet0.getVisits();
        java.lang.Integer int8 = pet0.getId();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(localDate6);
        org.junit.Assert.assertNotNull(visitCollection7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test261");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        owner0.setAddress("");
        java.lang.String str7 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test262");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test263");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("<null>");
        java.time.LocalDate localDate8 = null;
        pet0.setBirthDate(localDate8);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test264");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setAddress("hi!");
        owner0.setTelephone("");
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test265");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdatePetForm", true);
        owner0.setFirstName("<null>");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test266");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet39 = owner35.getPet("");
        java.lang.String str40 = owner35.getLastName();
        org.springframework.ui.ModelMap modelMap41 = null;
        java.lang.String str42 = petController2.initCreationForm(owner35, modelMap41);
        org.springframework.samples.petclinic.owner.Owner owner43 = new org.springframework.samples.petclinic.owner.Owner();
        owner43.setLastName("hi!");
        java.lang.String str46 = owner43.toString();
        java.lang.String str47 = owner43.toString();
        owner43.setCity("");
        java.lang.String str50 = owner43.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet51 = new org.springframework.samples.petclinic.owner.Pet();
        pet51.setId((java.lang.Integer) (-1));
        boolean boolean54 = pet51.isNew();
        org.springframework.validation.BindingResult bindingResult55 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes56 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str57 = petController2.processCreationForm(owner43, pet51, bindingResult55, redirectAttributes56);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet39);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdatePetForm" + "'", str42, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str50);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test267");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("<null>");
        java.lang.String str10 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = new org.springframework.samples.petclinic.owner.Pet();
        pet11.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection14 = pet11.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection15 = pet11.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection16 = pet11.getVisits();
        java.lang.Integer int17 = pet11.getId();
        owner0.addPet(pet11);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNotNull(visitCollection14);
        org.junit.Assert.assertNotNull(visitCollection15);
        org.junit.Assert.assertNotNull(visitCollection16);
        org.junit.Assert.assertNull(int17);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test268");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.String str3 = pet0.getName();
        java.lang.String str4 = pet0.toString();
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test269");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test270");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        java.lang.Integer int9 = owner0.getId();
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test271");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        owner0.setTelephone("<null>");
        org.springframework.samples.petclinic.owner.Pet pet9 = new org.springframework.samples.petclinic.owner.Pet();
        pet9.setName("hi!");
        java.lang.String str12 = pet9.toString();
        java.lang.String str13 = pet9.toString();
        java.lang.Integer int14 = pet9.getId();
        java.time.LocalDate localDate15 = null;
        pet9.setBirthDate(localDate15);
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.PetType petType18 = null;
        pet9.setType(petType18);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(int14);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test272");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setLastName("hi!");
        java.lang.String str8 = owner5.toString();
        owner5.setFirstName("<null>");
        owner5.setTelephone("<null>");
        owner5.setFirstName("<null>");
        java.lang.String str15 = owner5.toString();
        org.springframework.ui.ModelMap modelMap16 = null;
        java.lang.String str17 = petController2.initCreationForm(owner5, modelMap16);
        org.springframework.web.bind.WebDataBinder webDataBinder18 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test273");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        java.lang.String str6 = owner0.toString();
        owner0.setAddress("<null>");
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test274");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        java.lang.String str6 = pet0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test275");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        java.lang.String str8 = petController6.initUpdateForm();
        java.lang.String str9 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner10.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str16 = owner10.toString();
        owner10.setTelephone("<null>");
        owner10.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap21 = null;
        java.lang.String str22 = petController6.initCreationForm(owner10, modelMap21);
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int24 = pet23.getId();
        java.lang.String str25 = pet23.toString();
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = petController2.processCreationForm(owner10, pet23, bindingResult26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdatePetForm" + "'", str8, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "pets/createOrUpdatePetForm" + "'", str22, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "<null>" + "'", str25, "<null>");
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test276");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test277");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        boolean boolean6 = pet0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test278");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        java.lang.String str22 = owner19.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test279");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        boolean boolean3 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        java.lang.String str5 = pet0.getName();
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        pet0.setName("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(localDate6);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test280");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet22 = petController2.findPet((int) (byte) 100, (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test281");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner5.getAddress();
        owner5.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean14 = pet13.isNew();
        org.springframework.samples.petclinic.owner.PetType petType15 = pet13.getType();
        org.springframework.samples.petclinic.owner.PetType petType16 = pet13.getType();
        owner5.addPet(pet13);
        owner0.addPet(pet13);
        java.time.LocalDate localDate19 = pet13.getBirthDate();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertNull(petType16);
        org.junit.Assert.assertNull(localDate19);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test282");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setAddress("hi!");
        java.lang.Integer int17 = owner4.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int17);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test283");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        boolean boolean26 = owner22.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test284");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str6 = owner5.getAddress();
        java.lang.String str7 = owner5.getTelephone();
        java.lang.String str8 = owner5.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet9 = new org.springframework.samples.petclinic.owner.Pet();
        pet9.setName("hi!");
        java.time.LocalDate localDate12 = pet9.getBirthDate();
        java.time.LocalDate localDate13 = null;
        pet9.setBirthDate(localDate13);
        org.springframework.samples.petclinic.owner.PetType petType15 = null;
        pet9.setType(petType15);
        java.lang.String str17 = pet9.toString();
        owner5.addPet(pet9);
        owner0.addPet(pet9);
        owner0.setCity("<null>");
        java.lang.String str22 = owner0.toString();
        java.lang.String str23 = owner0.getFirstName();
        java.lang.Class<?> wildcardClass24 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(localDate12);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test285");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        boolean boolean14 = owner4.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test286");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test287");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setLastName("hi!");
        java.lang.String str7 = owner4.toString();
        java.lang.String str8 = owner4.getTelephone();
        java.lang.String str9 = owner4.getCity();
        java.lang.String str10 = owner4.getAddress();
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection17 = pet15.getVisits();
        pet15.setName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Visit visit20 = null;
        pet15.addVisit(visit20);
        org.springframework.samples.petclinic.owner.Visit visit22 = null;
        pet15.addVisit(visit22);
        org.springframework.validation.BindingResult bindingResult24 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes25 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = petController2.processCreationForm(owner4, pet15, bindingResult24, redirectAttributes25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(visitCollection17);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test288");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet2);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test289");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.Integer int3 = pet0.getId();
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test290");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        pet0.setName("");
        java.lang.String str11 = pet0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test291");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet28 = petController2.findPet((int) '4', (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test292");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test293");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner12 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner12.getPet((java.lang.Integer) 10);
        java.lang.String str15 = owner12.getAddress();
        owner12.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner12.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner12, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner23 = petController2.findOwner(10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test294");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setLastName("hi!");
        java.lang.String str38 = owner35.toString();
        java.lang.String str39 = owner35.toString();
        owner35.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList42 = owner35.getPets();
        owner35.setTelephone("<null>");
        java.lang.String str45 = owner35.toString();
        owner35.setLastName("");
        org.springframework.ui.ModelMap modelMap48 = null;
        java.lang.String str49 = petController2.initCreationForm(owner35, modelMap48);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet52 = petController2.findPet((int) (byte) -1, (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList42);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "pets/createOrUpdatePetForm" + "'", str49, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test295");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        boolean boolean3 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        boolean boolean5 = pet0.isNew();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test296");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        boolean boolean3 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNull(petType5);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test297");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet("");
        java.lang.String str15 = owner4.getTelephone();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test298");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setLastName("hi!");
        owner4.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet18 = owner4.getPet("<null>", false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test299");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet39 = owner35.getPet("");
        java.lang.String str40 = owner35.getLastName();
        org.springframework.ui.ModelMap modelMap41 = null;
        java.lang.String str42 = petController2.initCreationForm(owner35, modelMap41);
        org.springframework.samples.petclinic.owner.Owner owner43 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str44 = owner43.toString();
        org.springframework.samples.petclinic.owner.Pet pet46 = owner43.getPet("hi!");
        java.lang.String str47 = owner43.getCity();
        boolean boolean48 = owner43.isNew();
        org.springframework.samples.petclinic.owner.Pet pet49 = new org.springframework.samples.petclinic.owner.Pet();
        pet49.setName("hi!");
        java.lang.String str52 = pet49.toString();
        java.lang.String str53 = pet49.toString();
        java.lang.Integer int54 = pet49.getId();
        pet49.setId((java.lang.Integer) 1);
        pet49.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection59 = pet49.getVisits();
        org.springframework.validation.BindingResult bindingResult60 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes61 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str62 = petController2.processCreationForm(owner43, pet49, bindingResult60, redirectAttributes61);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet39);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdatePetForm" + "'", str42, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet46);
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "hi!" + "'", str52, "hi!");
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "hi!" + "'", str53, "hi!");
        org.junit.Assert.assertNull(int54);
        org.junit.Assert.assertNotNull(visitCollection59);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test300");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.time.LocalDate localDate2 = null;
        pet0.setBirthDate(localDate2);
        java.lang.Integer int4 = pet0.getId();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test301");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        owner0.setFirstName("");
        owner0.setTelephone("");
        boolean boolean13 = owner0.isNew();
        java.lang.String str14 = owner0.getLastName();
        java.lang.Class<?> wildcardClass15 = owner0.getClass();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test302");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        owner4.setTelephone("");
        java.lang.String str15 = owner4.getCity();
        java.lang.Class<?> wildcardClass16 = owner4.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test303");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner33 = petController2.findOwner(10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test304");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("<null>");
        org.springframework.samples.petclinic.owner.PetType petType8 = pet0.getType();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        pet0.addVisit(visit9);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(petType8);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test305");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.lang.Integer int5 = pet0.getId();
        pet0.setId((java.lang.Integer) 1);
        pet0.setName("hi!");
        org.springframework.samples.petclinic.owner.PetType petType10 = pet0.getType();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(petType10);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test306");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 0);
        owner0.setAddress("");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test307");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        java.lang.String str20 = petController2.initUpdateForm();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "pets/createOrUpdatePetForm" + "'", str20, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test308");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        java.lang.String str8 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test309");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        org.springframework.samples.petclinic.owner.Owner owner32 = new org.springframework.samples.petclinic.owner.Owner();
        owner32.setLastName("hi!");
        java.lang.String str35 = owner32.toString();
        java.lang.String str36 = owner32.getAddress();
        java.lang.String str37 = owner32.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList38 = owner32.getPets();
        org.springframework.samples.petclinic.owner.Pet pet39 = new org.springframework.samples.petclinic.owner.Pet();
        pet39.setName("hi!");
        java.lang.String str42 = pet39.toString();
        java.lang.String str43 = pet39.toString();
        java.lang.Integer int44 = pet39.getId();
        pet39.setId((java.lang.Integer) 1);
        pet39.setName("hi!");
        java.time.LocalDate localDate49 = null;
        pet39.setBirthDate(localDate49);
        org.springframework.validation.BindingResult bindingResult51 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes52 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str53 = petController2.processCreationForm(owner32, pet39, bindingResult51, redirectAttributes52);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
        org.junit.Assert.assertNotNull(petList38);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "hi!" + "'", str42, "hi!");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "hi!" + "'", str43, "hi!");
        org.junit.Assert.assertNull(int44);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test310");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner5.getAddress();
        owner5.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean14 = pet13.isNew();
        org.springframework.samples.petclinic.owner.PetType petType15 = pet13.getType();
        org.springframework.samples.petclinic.owner.PetType petType16 = pet13.getType();
        owner5.addPet(pet13);
        owner0.addPet(pet13);
        org.springframework.samples.petclinic.owner.Pet pet19 = new org.springframework.samples.petclinic.owner.Pet();
        pet19.setId((java.lang.Integer) 100);
        boolean boolean22 = pet19.isNew();
        org.springframework.samples.petclinic.owner.Visit visit23 = null;
        pet19.addVisit(visit23);
        java.time.LocalDate localDate25 = pet19.getBirthDate();
        owner0.addPet(pet19);
        org.springframework.samples.petclinic.owner.PetType petType27 = pet19.getType();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertNull(petType16);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNull(localDate25);
        org.junit.Assert.assertNull(petType27);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test311");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setLastName("hi!");
        java.lang.String str38 = owner35.toString();
        java.lang.String str39 = owner35.toString();
        owner35.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList42 = owner35.getPets();
        owner35.setTelephone("<null>");
        java.lang.String str45 = owner35.toString();
        owner35.setLastName("");
        org.springframework.ui.ModelMap modelMap48 = null;
        java.lang.String str49 = petController2.initCreationForm(owner35, modelMap48);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection50 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList42);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "pets/createOrUpdatePetForm" + "'", str49, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test312");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        owner0.setFirstName("");
        owner0.setTelephone("");
        boolean boolean13 = owner0.isNew();
        java.lang.String str14 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("<null>", false);
        org.springframework.samples.petclinic.owner.Pet pet20 = owner0.getPet("", false);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNull(pet20);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test313");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setLastName("hi!");
        java.lang.String str13 = owner10.toString();
        java.lang.String str14 = owner10.getTelephone();
        owner10.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet17 = new org.springframework.samples.petclinic.owner.Pet();
        pet17.setName("hi!");
        java.time.LocalDate localDate20 = pet17.getBirthDate();
        java.time.LocalDate localDate21 = null;
        pet17.setBirthDate(localDate21);
        pet17.setName("pets/createOrUpdatePetForm");
        pet17.setId((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult27 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes28 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = petController2.processCreationForm(owner10, pet17, bindingResult27, redirectAttributes28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(localDate20);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test314");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setAddress("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner4.getPet("pets/createOrUpdatePetForm", false);
        java.lang.String str20 = owner4.getCity();
        java.lang.Class<?> wildcardClass21 = owner4.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "pets/createOrUpdatePetForm" + "'", str20, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test315");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getFirstName();
        owner0.setFirstName("<null>");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test316");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner10.getPet((java.lang.Integer) 10);
        java.lang.String str13 = owner10.getAddress();
        owner10.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner10.getPet((java.lang.Integer) 10);
        java.lang.String str18 = owner10.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList19 = owner10.getPets();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner24 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str25 = owner24.getAddress();
        owner24.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner24, modelMap28);
        owner24.setLastName("");
        owner24.setCity("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet34 = new org.springframework.samples.petclinic.owner.Pet();
        pet34.setName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit37 = null;
        pet34.addVisit(visit37);
        java.lang.String str39 = pet34.getName();
        owner24.addPet(pet34);
        org.springframework.validation.BindingResult bindingResult41 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes42 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str43 = petController2.processCreationForm(owner10, pet34, bindingResult41, redirectAttributes42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNotNull(petList19);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "hi!" + "'", str39, "hi!");
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test317");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        owner4.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner4.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test318");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository11 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository12 = null;
        org.springframework.samples.petclinic.owner.PetController petController13 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository11, petTypeRepository12);
        java.lang.String str14 = petController13.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner15 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str16 = owner15.getAddress();
        owner15.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap19 = null;
        java.lang.String str20 = petController13.initCreationForm(owner15, modelMap19);
        owner15.setLastName("");
        owner15.setCity("pets/createOrUpdatePetForm");
        java.lang.String str25 = owner15.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet26 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean27 = pet26.isNew();
        java.lang.String str28 = pet26.getName();
        java.lang.String str29 = pet26.getName();
        java.time.LocalDate localDate30 = pet26.getBirthDate();
        org.springframework.validation.BindingResult bindingResult31 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes32 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str33 = petController2.processUpdateForm(owner15, pet26, bindingResult31, redirectAttributes32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdatePetForm" + "'", str14, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "pets/createOrUpdatePetForm" + "'", str20, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(localDate30);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test319");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        java.lang.Integer int22 = owner14.getId();
        org.springframework.samples.petclinic.owner.Pet pet24 = owner14.getPet((java.lang.Integer) (-1));
        owner14.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet27 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int28 = pet27.getId();
        pet27.setName("");
        org.springframework.samples.petclinic.owner.Visit visit31 = null;
        pet27.addVisit(visit31);
        java.lang.String str33 = pet27.getName();
        org.springframework.validation.BindingResult bindingResult34 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes35 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = petController2.processCreationForm(owner14, pet27, bindingResult34, redirectAttributes35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNull(pet24);
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test320");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        owner0.setTelephone("<null>");
        owner0.setFirstName("<null>");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test321");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        org.springframework.samples.petclinic.owner.PetType petType6 = pet0.getType();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNull(petType5);
        org.junit.Assert.assertNull(petType6);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test322");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet39 = owner35.getPet("");
        java.lang.String str40 = owner35.getLastName();
        org.springframework.ui.ModelMap modelMap41 = null;
        java.lang.String str42 = petController2.initCreationForm(owner35, modelMap41);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection43 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet39);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdatePetForm" + "'", str42, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test323");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(petType3);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test324");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType3 = pet0.getType();
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        pet0.addVisit(visit5);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(petType3);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test325");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setAddress("<null>");
        owner0.setCity("hi!");
        java.lang.String str11 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test326");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test327");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test328");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getCity();
        boolean boolean14 = owner4.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner4.getPets();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(petList15);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test329");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test330");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str12 = owner6.toString();
        owner6.setTelephone("<null>");
        owner6.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner6, modelMap17);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList19 = owner6.getPets();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList19);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test331");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.toString();
        owner4.setFirstName("pets/createOrUpdatePetForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner4.getPets();
        owner4.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet22 = owner4.getPet("<null>", true);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertNull(pet22);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test332");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        boolean boolean6 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        org.springframework.samples.petclinic.owner.PetType petType17 = pet15.getType();
        org.springframework.samples.petclinic.owner.PetType petType18 = pet15.getType();
        owner7.addPet(pet15);
        owner0.addPet(pet15);
        org.springframework.samples.petclinic.owner.PetType petType21 = null;
        pet15.setType(petType21);
        org.springframework.samples.petclinic.owner.PetType petType23 = null;
        pet15.setType(petType23);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(petType17);
        org.junit.Assert.assertNull(petType18);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test333");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        pet5.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet5.addVisit(visit8);
        owner0.addPet(pet5);
        java.time.LocalDate localDate11 = pet5.getBirthDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(localDate11);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test334");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test335");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner0.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet10 = new org.springframework.samples.petclinic.owner.Pet();
        pet10.setName("hi!");
        java.lang.String str13 = pet10.toString();
        java.lang.String str14 = pet10.toString();
        java.lang.Integer int15 = pet10.getId();
        pet10.setId((java.lang.Integer) 1);
        owner0.addPet(pet10);
        org.springframework.samples.petclinic.owner.Pet pet20 = owner0.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(pet20);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test336");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setLastName("hi!");
        java.lang.String str13 = owner10.toString();
        java.lang.String str14 = owner10.toString();
        owner10.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner10.getPets();
        owner10.setTelephone("<null>");
        java.lang.String str20 = owner10.toString();
        owner10.setLastName("");
        org.springframework.ui.ModelMap modelMap23 = null;
        java.lang.String str24 = petController2.initCreationForm(owner10, modelMap23);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection25 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test337");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        java.lang.String str36 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection37 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test338");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        pet0.setName("<null>");
        java.time.LocalDate localDate8 = null;
        pet0.setBirthDate(localDate8);
        java.time.LocalDate localDate10 = null;
        pet0.setBirthDate(localDate10);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test339");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.time.LocalDate localDate9 = pet0.getBirthDate();
        java.time.LocalDate localDate10 = null;
        pet0.setBirthDate(localDate10);
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(localDate9);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test340");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        owner4.setAddress("hi!");
        java.lang.String str15 = owner4.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test341");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test342");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection8 = pet0.getVisits();
        boolean boolean9 = pet0.isNew();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertNotNull(visitCollection8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test343");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str12 = owner6.toString();
        owner6.setTelephone("<null>");
        owner6.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner6, modelMap17);
        owner6.setFirstName("hi!");
        owner6.setId((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test344");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("hi!");
        java.time.LocalDate localDate7 = pet0.getBirthDate();
        java.time.LocalDate localDate8 = null;
        pet0.setBirthDate(localDate8);
        org.junit.Assert.assertNull(localDate7);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test345");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getAddress();
        java.lang.String str5 = owner0.getLastName();
        owner0.setAddress("<null>");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test346");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        pet0.setName("<null>");
        java.lang.String str4 = pet0.toString();
        java.time.LocalDate localDate5 = null;
        pet0.setBirthDate(localDate5);
        org.junit.Assert.assertNull(localDate1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test347");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        java.lang.Integer int4 = pet0.getId();
        java.lang.String str5 = pet0.getName();
        java.lang.Integer int6 = pet0.getId();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test348");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        pet0.setName("<null>");
        java.lang.String str4 = pet0.getName();
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(localDate1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test349");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet37 = petController2.findPet(1, (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test350");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        org.springframework.web.bind.WebDataBinder webDataBinder36 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test351");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setLastName("hi!");
        java.lang.String str38 = owner35.toString();
        java.lang.String str39 = owner35.toString();
        owner35.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList42 = owner35.getPets();
        owner35.setTelephone("<null>");
        java.lang.String str45 = owner35.toString();
        owner35.setLastName("");
        org.springframework.ui.ModelMap modelMap48 = null;
        java.lang.String str49 = petController2.initCreationForm(owner35, modelMap48);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList50 = owner35.getPets();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList42);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "pets/createOrUpdatePetForm" + "'", str49, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList50);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test352");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setCity("");
        java.lang.String str12 = owner4.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) (-1));
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner4.getPets();
        java.lang.String str16 = owner4.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNotNull(petList15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test353");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet37 = owner35.getPet((java.lang.Integer) 10);
        java.lang.String str38 = owner35.getAddress();
        owner35.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList41 = owner35.getPets();
        java.lang.String str42 = owner35.getAddress();
        java.lang.String str43 = owner35.toString();
        org.springframework.samples.petclinic.owner.Pet pet46 = owner35.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet47 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int48 = pet47.getId();
        java.lang.Integer int49 = pet47.getId();
        java.lang.String str50 = pet47.getName();
        java.lang.String str51 = pet47.toString();
        java.time.LocalDate localDate52 = pet47.getBirthDate();
        org.springframework.validation.BindingResult bindingResult53 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes54 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str55 = petController2.processCreationForm(owner35, pet47, bindingResult53, redirectAttributes54);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet37);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(petList41);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNull(pet46);
        org.junit.Assert.assertNull(int48);
        org.junit.Assert.assertNull(int49);
        org.junit.Assert.assertNull(str50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "<null>" + "'", str51, "<null>");
        org.junit.Assert.assertNull(localDate52);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test354");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 0);
        java.lang.String str14 = owner4.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner4.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test355");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("hi!", true);
        owner0.setFirstName("<null>");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test356");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType5 = null;
        pet0.setType(petType5);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test357");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        org.springframework.samples.petclinic.owner.Visit visit3 = null;
        pet0.addVisit(visit3);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test358");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection22 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test359");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("");
        owner0.setFirstName("hi!");
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test360");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setAddress("");
        owner0.setCity("");
        java.lang.String str14 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test361");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner37 = petController2.findOwner((int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test362");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet38 = petController2.findPet((int) (short) 1, (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test363");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection15 = pet8.getVisits();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNotNull(visitCollection15);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test364");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType9 = null;
        pet0.setType(petType9);
        pet0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test365");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.String str3 = owner0.getFirstName();
        owner0.setTelephone("");
        java.lang.Class<?> wildcardClass6 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test366");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner11 = petController2.findOwner((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test367");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit3 = null;
        pet0.addVisit(visit3);
        java.lang.Class<?> wildcardClass5 = pet0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test368");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        java.lang.String str15 = pet8.getName();
        java.lang.String str16 = pet8.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test369");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getLastName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test370");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setCity("hi!");
        owner4.setLastName("");
        java.lang.Integer int19 = owner4.getId();
        java.lang.String str20 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int19);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test371");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        owner0.setTelephone("<null>");
        owner0.setFirstName("<null>");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        owner0.setCity("hi!");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test372");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.time.LocalDate localDate5 = null;
        pet0.setBirthDate(localDate5);
        java.lang.String str7 = pet0.toString();
        java.lang.String str8 = pet0.getName();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        pet0.addVisit(visit9);
        java.lang.String str11 = pet0.getName();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test373");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = null;
        pet0.addVisit(visit2);
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test374");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = petType5.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(petType5);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test375");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("hi!");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test376");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str12 = owner6.toString();
        owner6.setTelephone("<null>");
        owner6.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner6, modelMap17);
        org.springframework.web.bind.WebDataBinder webDataBinder19 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test377");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getFirstName();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test378");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner12 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner12.getPet((java.lang.Integer) 10);
        java.lang.String str15 = owner12.getAddress();
        owner12.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner12.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner12, modelMap20);
        owner12.setFirstName("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test379");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setCity("");
        java.lang.String str12 = owner4.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) (-1));
        java.lang.String str15 = owner4.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test380");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str6 = owner0.getCity();
        owner0.setFirstName("<null>");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test381");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test382");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        java.time.LocalDate localDate8 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType9 = null;
        pet0.setType(petType9);
        java.time.LocalDate localDate11 = null;
        pet0.setBirthDate(localDate11);
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test383");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str11 = owner10.getAddress();
        owner10.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner10.getPets();
        java.lang.String str15 = owner10.toString();
        owner10.setLastName("pets/createOrUpdatePetForm");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController2.initCreationForm(owner10, modelMap18);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Collection<org.springframework.samples.petclinic.owner.PetType> petTypeCollection20 = petController2.populatePetTypes();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.PetTypeRepository.findPetTypes()\" because \"this.types\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test384");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        owner10.setLastName("hi!");
        java.lang.String str13 = owner10.toString();
        java.lang.String str14 = owner10.toString();
        owner10.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner10.getPets();
        owner10.setTelephone("<null>");
        java.lang.String str20 = owner10.toString();
        owner10.setLastName("");
        org.springframework.ui.ModelMap modelMap23 = null;
        java.lang.String str24 = petController2.initCreationForm(owner10, modelMap23);
        org.springframework.web.bind.WebDataBinder webDataBinder25 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder25);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test385");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean9 = pet8.isNew();
        java.lang.String str10 = pet8.getName();
        java.lang.String str11 = pet8.getName();
        pet8.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit14 = null;
        pet8.addVisit(visit14);
        java.time.LocalDate localDate16 = pet8.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType17 = null;
        pet8.setType(petType17);
        java.lang.String str19 = pet8.toString();
        pet8.setName("hi!");
        owner0.addPet(pet8);
        java.lang.String str23 = pet8.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(localDate16);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "<null>" + "'", str19, "<null>");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test386");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        java.lang.String str26 = owner22.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test387");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setFirstName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        pet14.setId((java.lang.Integer) 100);
        boolean boolean17 = pet14.isNew();
        owner4.addPet(pet14);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test388");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getCity();
        owner0.setAddress("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test389");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        owner4.setTelephone("");
        java.lang.String str15 = owner4.getCity();
        java.lang.String str16 = owner4.getCity();
        boolean boolean17 = owner4.isNew();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test390");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        owner0.setTelephone("<null>");
        owner0.setLastName("hi!");
        java.lang.String str11 = owner0.getLastName();
        java.lang.Integer int12 = owner0.getId();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertNull(int12);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test391");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str7 = owner0.getTelephone();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test392");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", true);
        java.lang.String str12 = owner0.getAddress();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test393");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getCity();
        owner4.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = new org.springframework.samples.petclinic.owner.Pet();
        pet16.setId((java.lang.Integer) (-1));
        pet16.setId((java.lang.Integer) 0);
        java.lang.String str21 = pet16.toString();
        owner4.addPet(pet16);
        org.springframework.samples.petclinic.owner.Pet pet24 = owner4.getPet("<null>");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "<null>" + "'", str21, "<null>");
        org.junit.Assert.assertNull(pet24);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test394");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet38 = petController2.findPet((int) 'a', (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test395");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        java.lang.String str36 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder37 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder37);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test396");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        java.lang.String str6 = pet0.getName();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test397");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        owner0.setFirstName("hi!");
        owner0.setLastName("");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test398");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        java.lang.String str26 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner27 = new org.springframework.samples.petclinic.owner.Owner();
        owner27.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet32 = owner27.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str33 = owner27.toString();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner27, modelMap34);
        org.springframework.web.bind.WebDataBinder webDataBinder36 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "pets/createOrUpdatePetForm" + "'", str26, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet32);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test399");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(petType2);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test400");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("<null>");
        java.lang.String str10 = owner0.toString();
        owner0.setLastName("");
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test401");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setLastName("<null>");
        java.lang.String str6 = owner0.getFirstName();
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test402");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        pet0.setName("");
        java.lang.Class<?> wildcardClass8 = pet0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test403");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        java.lang.String str36 = petController2.initUpdateForm();
        java.lang.String str37 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner38 = null;
        org.springframework.samples.petclinic.owner.Pet pet39 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean40 = pet39.isNew();
        org.springframework.samples.petclinic.owner.PetType petType41 = pet39.getType();
        java.time.LocalDate localDate42 = null;
        pet39.setBirthDate(localDate42);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection44 = pet39.getVisits();
        pet39.setName("");
        org.springframework.validation.BindingResult bindingResult47 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes48 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str49 = petController2.processUpdateForm(owner38, pet39, bindingResult47, redirectAttributes48);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "pets/createOrUpdatePetForm" + "'", str37, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNull(petType41);
        org.junit.Assert.assertNotNull(visitCollection44);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test404");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        boolean boolean6 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        org.springframework.samples.petclinic.owner.PetType petType17 = pet15.getType();
        org.springframework.samples.petclinic.owner.PetType petType18 = pet15.getType();
        owner7.addPet(pet15);
        owner0.addPet(pet15);
        java.time.LocalDate localDate21 = pet15.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType22 = pet15.getType();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(petType17);
        org.junit.Assert.assertNull(petType18);
        org.junit.Assert.assertNull(localDate21);
        org.junit.Assert.assertNull(petType22);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test405");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setAddress("hi!");
        java.lang.String str3 = owner0.toString();
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test406");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.samples.petclinic.owner.Owner owner35 = new org.springframework.samples.petclinic.owner.Owner();
        owner35.setLastName("hi!");
        java.lang.String str38 = owner35.toString();
        java.lang.String str39 = owner35.toString();
        owner35.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList42 = owner35.getPets();
        owner35.setTelephone("<null>");
        java.lang.String str45 = owner35.toString();
        owner35.setLastName("");
        org.springframework.ui.ModelMap modelMap48 = null;
        java.lang.String str49 = petController2.initCreationForm(owner35, modelMap48);
        org.springframework.web.bind.WebDataBinder webDataBinder50 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder50);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList42);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "pets/createOrUpdatePetForm" + "'", str49, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test407");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setLastName("");
        owner0.setFirstName("");
        java.lang.String str14 = owner0.getFirstName();
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test408");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository11 = null;
        org.springframework.samples.petclinic.owner.PetController petController12 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository10, petTypeRepository11);
        java.lang.String str13 = petController12.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str15 = owner14.getAddress();
        owner14.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap18 = null;
        java.lang.String str19 = petController12.initCreationForm(owner14, modelMap18);
        owner14.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet23 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet24 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean25 = pet24.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection26 = pet24.getVisits();
        pet24.setName("pets/createOrUpdatePetForm");
        owner14.addPet(pet24);
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController2.initCreationForm(owner14, modelMap30);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet34 = petController2.findPet(0, (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(visitCollection26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test409");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        owner22.setTelephone("hi!");
        java.lang.String str25 = owner22.getAddress();
        java.lang.String str26 = owner22.getTelephone();
        owner22.setTelephone("");
        java.lang.String str29 = owner22.getCity();
        java.lang.String str30 = owner22.getFirstName();
        org.springframework.ui.ModelMap modelMap31 = null;
        java.lang.String str32 = petController2.initCreationForm(owner22, modelMap31);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner34 = petController2.findOwner((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "pets/createOrUpdatePetForm" + "'", str32, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test410");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner6 = petController2.findOwner(0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test411");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner6.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str12 = owner6.toString();
        owner6.setTelephone("<null>");
        owner6.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner6, modelMap17);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Owner owner20 = petController2.findOwner(10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test412");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 1);
        owner0.setFirstName("<null>");
        java.lang.Integer int16 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test413");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getTelephone();
        owner0.setTelephone("");
        owner0.setLastName("<null>");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test414");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test415");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        boolean boolean6 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner7.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        org.springframework.samples.petclinic.owner.PetType petType17 = pet15.getType();
        org.springframework.samples.petclinic.owner.PetType petType18 = pet15.getType();
        owner7.addPet(pet15);
        owner0.addPet(pet15);
        java.lang.String str21 = owner0.getFirstName();
        java.lang.String str22 = owner0.getLastName();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(petType17);
        org.junit.Assert.assertNull(petType18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test416");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        java.lang.String str14 = owner7.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setName("hi!");
        java.lang.String str18 = pet15.toString();
        java.lang.String str19 = pet15.toString();
        java.lang.Integer int20 = pet15.getId();
        owner7.addPet(pet15);
        java.lang.String str22 = pet15.getName();
        owner0.addPet(pet15);
        org.springframework.samples.petclinic.owner.PetType petType24 = null;
        pet15.setType(petType24);
        java.time.LocalDate localDate26 = pet15.getBirthDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertNull(localDate26);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test417");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNull(petType5);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test418");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.time.LocalDate localDate5 = null;
        pet0.setBirthDate(localDate5);
        java.lang.String str7 = pet0.toString();
        java.lang.String str8 = pet0.getName();
        java.time.LocalDate localDate9 = pet0.getBirthDate();
        java.time.LocalDate localDate10 = null;
        pet0.setBirthDate(localDate10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "<null>" + "'", str7, "<null>");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(localDate9);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test419");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getLastName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test420");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        owner0.setFirstName("");
        owner0.setTelephone("");
        boolean boolean13 = owner0.isNew();
        java.lang.String str14 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("<null>", false);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = pet17.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test421");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNull(petType5);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test422");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getFirstName();
        owner5.setFirstName("<null>");
        boolean boolean13 = owner5.isNew();
        owner5.setAddress("<null>");
        java.lang.String str16 = owner5.getFirstName();
        java.lang.String str17 = owner5.getCity();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test423");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner0.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test424");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.String str1 = pet0.toString();
        java.time.LocalDate localDate2 = pet0.getBirthDate();
        java.lang.Integer int3 = pet0.getId();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "<null>" + "'", str1, "<null>");
        org.junit.Assert.assertNull(localDate2);
        org.junit.Assert.assertNull(int3);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test425");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getCity();
        boolean boolean14 = owner4.isNew();
        java.lang.String str15 = owner4.toString();
        java.lang.String str16 = owner4.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test426");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.toString();
        owner0.setAddress("<null>");
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test427");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str8 = owner0.getCity();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test428");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.String str12 = owner4.toString();
        java.lang.String str13 = owner4.getCity();
        java.lang.String str14 = owner4.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner4.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test429");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner10.getPet((java.lang.Integer) 10);
        java.lang.String str13 = owner10.getAddress();
        owner10.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner10.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet18 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean19 = pet18.isNew();
        org.springframework.samples.petclinic.owner.PetType petType20 = pet18.getType();
        org.springframework.samples.petclinic.owner.PetType petType21 = pet18.getType();
        owner10.addPet(pet18);
        owner10.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str25 = owner10.toString();
        org.springframework.samples.petclinic.owner.Pet pet26 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean27 = pet26.isNew();
        java.lang.String str28 = pet26.getName();
        java.lang.String str29 = pet26.getName();
        pet26.setId((java.lang.Integer) 0);
        pet26.setName("<null>");
        org.springframework.validation.BindingResult bindingResult34 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes35 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = petController2.processUpdateForm(owner10, pet26, bindingResult34, redirectAttributes35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNull(petType20);
        org.junit.Assert.assertNull(petType21);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str29);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test430");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository21 = null;
        org.springframework.samples.petclinic.owner.PetController petController22 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository20, petTypeRepository21);
        java.lang.String str23 = petController22.initUpdateForm();
        java.lang.String str24 = petController22.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner25 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet27 = owner25.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap28 = null;
        java.lang.String str29 = petController22.initCreationForm(owner25, modelMap28);
        java.lang.String str30 = owner25.getFirstName();
        owner25.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap33 = null;
        java.lang.String str34 = petController2.initCreationForm(owner25, modelMap33);
        org.springframework.web.bind.WebDataBinder webDataBinder35 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "pets/createOrUpdatePetForm" + "'", str34, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test431");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet6 = petController2.findPet((int) (byte) 100, (java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test432");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        owner5.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner5.getPets();
        owner5.setCity("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList12);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test433");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str6 = owner0.toString();
        owner0.setTelephone("<null>");
        org.springframework.samples.petclinic.owner.Pet pet9 = new org.springframework.samples.petclinic.owner.Pet();
        pet9.setName("hi!");
        java.lang.String str12 = pet9.toString();
        java.lang.String str13 = pet9.toString();
        java.lang.Integer int14 = pet9.getId();
        java.time.LocalDate localDate15 = null;
        pet9.setBirthDate(localDate15);
        owner0.addPet(pet9);
        org.springframework.samples.petclinic.owner.PetType petType18 = pet9.getType();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertNull(petType18);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test434");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", true);
        java.lang.String str14 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str17 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet19 = owner0.getPet((java.lang.Integer) 0);
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test435");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str6 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test436");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.Integer int3 = pet0.getId();
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        pet0.setName("<null>");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test437");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", true);
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test438");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        owner5.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner5.getPets();
        java.lang.Integer int13 = owner5.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test439");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setLastName("hi!");
        java.lang.String str8 = owner5.toString();
        owner5.setFirstName("<null>");
        owner5.setTelephone("<null>");
        owner5.setFirstName("<null>");
        java.lang.String str15 = owner5.toString();
        org.springframework.ui.ModelMap modelMap16 = null;
        java.lang.String str17 = petController2.initCreationForm(owner5, modelMap16);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList18 = owner5.getPets();
        owner5.setTelephone("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList18);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test440");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setAddress("hi!");
        java.lang.String str3 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test441");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test442");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test443");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test444");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getCity();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test445");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository5 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository6 = null;
        org.springframework.samples.petclinic.owner.PetController petController7 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository5, petTypeRepository6);
        java.lang.String str8 = petController7.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str10 = owner9.getAddress();
        owner9.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap13 = null;
        java.lang.String str14 = petController7.initCreationForm(owner9, modelMap13);
        owner9.setLastName("");
        java.lang.String str17 = owner9.toString();
        java.lang.String str18 = owner9.getCity();
        owner9.setTelephone("hi!");
        org.springframework.ui.ModelMap modelMap21 = null;
        java.lang.String str22 = petController2.initCreationForm(owner9, modelMap21);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdatePetForm" + "'", str8, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdatePetForm" + "'", str14, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "pets/createOrUpdatePetForm" + "'", str22, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test446");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet8 = new org.springframework.samples.petclinic.owner.Pet();
        pet8.setName("hi!");
        java.lang.String str11 = pet8.toString();
        java.lang.String str12 = pet8.toString();
        java.lang.Integer int13 = pet8.getId();
        owner0.addPet(pet8);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList15 = owner0.getPets();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNotNull(petList15);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test447");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        java.lang.Integer int12 = owner4.getId();
        owner4.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setId((java.lang.Integer) (-1));
        pet15.setId((java.lang.Integer) 0);
        java.lang.String str20 = pet15.toString();
        owner4.addPet(pet15);
        java.lang.String str22 = owner4.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "<null>" + "'", str20, "<null>");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test448");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet5 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean6 = pet5.isNew();
        java.lang.String str7 = pet5.getName();
        java.lang.String str8 = pet5.getName();
        pet5.setId((java.lang.Integer) 0);
        pet5.setName("<null>");
        pet5.setId((java.lang.Integer) 10);
        owner0.addPet(pet5);
        java.lang.String str16 = pet5.getName();
        java.lang.String str17 = pet5.getName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "<null>" + "'", str16, "<null>");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "<null>" + "'", str17, "<null>");
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test449");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        owner0.setTelephone("<null>");
        owner0.setFirstName("<null>");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        owner0.setFirstName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test450");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.String str11 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner12 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner12.getPet((java.lang.Integer) 10);
        java.lang.String str15 = owner12.getAddress();
        owner12.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner12.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner12, modelMap20);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository22 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository23 = null;
        org.springframework.samples.petclinic.owner.PetController petController24 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository22, petTypeRepository23);
        java.lang.String str25 = petController24.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository26 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository27 = null;
        org.springframework.samples.petclinic.owner.PetController petController28 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository26, petTypeRepository27);
        java.lang.String str29 = petController28.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner30 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str31 = owner30.getAddress();
        owner30.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController28.initCreationForm(owner30, modelMap34);
        owner30.setLastName("");
        java.lang.String str38 = owner30.getCity();
        org.springframework.ui.ModelMap modelMap39 = null;
        java.lang.String str40 = petController24.initCreationForm(owner30, modelMap39);
        org.springframework.samples.petclinic.owner.Owner owner41 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap42 = null;
        java.lang.String str43 = petController24.initCreationForm(owner41, modelMap42);
        org.springframework.ui.ModelMap modelMap44 = null;
        java.lang.String str45 = petController2.initCreationForm(owner41, modelMap44);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet48 = petController2.findPet((int) (short) 100, (java.lang.Integer) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(pet19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "pets/createOrUpdatePetForm" + "'", str40, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "pets/createOrUpdatePetForm" + "'", str43, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "pets/createOrUpdatePetForm" + "'", str45, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test451");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str23 = owner22.toString();
        org.springframework.ui.ModelMap modelMap24 = null;
        java.lang.String str25 = petController2.initCreationForm(owner22, modelMap24);
        org.springframework.samples.petclinic.owner.Owner owner26 = new org.springframework.samples.petclinic.owner.Owner();
        owner26.setLastName("hi!");
        java.lang.String str29 = owner26.toString();
        java.lang.String str30 = owner26.toString();
        owner26.setCity("");
        java.lang.String str33 = owner26.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet35 = owner26.getPet("pets/createOrUpdatePetForm");
        owner26.setAddress("");
        owner26.setCity("");
        org.springframework.ui.ModelMap modelMap40 = null;
        java.lang.String str41 = petController2.initCreationForm(owner26, modelMap40);
        org.springframework.web.bind.WebDataBinder webDataBinder42 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initPetBinder(webDataBinder42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setValidator(org.springframework.validation.Validator)\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "pets/createOrUpdatePetForm" + "'", str41, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test452");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setAddress("");
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test453");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setAddress("");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test454");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType7 = pet0.getType();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(localDate6);
        org.junit.Assert.assertNull(petType7);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test455");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        java.lang.String str6 = pet0.toString();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "<null>" + "'", str6, "<null>");
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test456");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test457");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        java.lang.String str36 = petController2.initUpdateForm();
        java.lang.String str37 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder38 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder38);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "pets/createOrUpdatePetForm" + "'", str37, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test458");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setCity("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test459");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        owner0.setFirstName("<null>");
        java.lang.String str12 = owner0.getTelephone();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test460");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner4.getPet((java.lang.Integer) 10);
        java.lang.String str7 = owner4.getAddress();
        owner4.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController2.initCreationForm(owner4, modelMap12);
        org.springframework.samples.petclinic.owner.Owner owner14 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner14.getPet((java.lang.Integer) 10);
        java.lang.String str17 = owner14.getAddress();
        owner14.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet21 = owner14.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet22 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean23 = pet22.isNew();
        org.springframework.samples.petclinic.owner.PetType petType24 = pet22.getType();
        org.springframework.samples.petclinic.owner.PetType petType25 = pet22.getType();
        owner14.addPet(pet22);
        java.lang.String str27 = owner14.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet28 = new org.springframework.samples.petclinic.owner.Pet();
        pet28.setName("hi!");
        java.lang.String str31 = pet28.toString();
        java.lang.String str32 = pet28.toString();
        java.lang.Integer int33 = pet28.getId();
        java.lang.Integer int34 = pet28.getId();
        org.springframework.validation.BindingResult bindingResult35 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes36 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str37 = petController2.processUpdateForm(owner14, pet28, bindingResult35, redirectAttributes36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNull(petType24);
        org.junit.Assert.assertNull(petType25);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "hi!" + "'", str32, "hi!");
        org.junit.Assert.assertNull(int33);
        org.junit.Assert.assertNull(int34);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test461");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet6 = owner4.getPet((java.lang.Integer) 10);
        java.lang.String str7 = owner4.getAddress();
        owner4.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner4.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController2.initCreationForm(owner4, modelMap12);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository15 = null;
        org.springframework.samples.petclinic.owner.PetController petController16 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository14, petTypeRepository15);
        java.lang.String str17 = petController16.initUpdateForm();
        java.lang.String str18 = petController16.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet21 = owner19.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap22 = null;
        java.lang.String str23 = petController16.initCreationForm(owner19, modelMap22);
        java.lang.String str24 = owner19.getFirstName();
        owner19.setFirstName("<null>");
        owner19.setFirstName("<null>");
        org.springframework.ui.ModelMap modelMap29 = null;
        java.lang.String str30 = petController2.initCreationForm(owner19, modelMap29);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "pets/createOrUpdatePetForm" + "'", str30, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test462");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        owner0.setAddress("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test463");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        owner0.setFirstName("hi!");
        owner0.setFirstName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 0);
        owner0.setFirstName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test464");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("<null>");
        java.lang.String str10 = owner0.toString();
        owner0.setLastName("");
        owner0.setLastName("");
        java.lang.String str15 = owner0.getLastName();
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test465");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        owner0.setFirstName("");
        java.lang.Integer int13 = owner0.getId();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(int13);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test466");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setAddress("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet19 = owner4.getPet("pets/createOrUpdatePetForm", false);
        owner4.setCity("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet19);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test467");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getCity();
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test468");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str8 = owner7.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner7.getPet("pets/createOrUpdatePetForm");
        java.lang.String str11 = owner7.toString();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner7.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet14 = new org.springframework.samples.petclinic.owner.Pet();
        pet14.setName("hi!");
        java.time.LocalDate localDate17 = pet14.getBirthDate();
        java.time.LocalDate localDate18 = null;
        pet14.setBirthDate(localDate18);
        pet14.setName("hi!");
        org.springframework.validation.BindingResult bindingResult22 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes23 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = petController2.processUpdateForm(owner7, pet14, bindingResult22, redirectAttributes23);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(localDate17);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test469");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet12 = petController2.findPet((int) (byte) 10, (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test470");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("pets/createOrUpdatePetForm", false);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test471");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.PetType petType5 = pet0.getType();
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        pet0.setName("");
        org.springframework.samples.petclinic.owner.PetType petType10 = pet0.getType();
        org.junit.Assert.assertNull(petType5);
        org.junit.Assert.assertNull(petType10);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test472");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setAddress("<null>");
        owner0.setCity("hi!");
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test473");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet12 = petController2.findPet((int) '4', (java.lang.Integer) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test474");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.lang.String str5 = pet0.getName();
        java.lang.String str6 = pet0.getName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test475");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        org.springframework.samples.petclinic.owner.Owner owner10 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner10.getPet((java.lang.Integer) 10);
        java.lang.String str13 = owner10.getAddress();
        owner10.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList16 = owner10.getPets();
        java.lang.Integer int17 = owner10.getId();
        org.springframework.samples.petclinic.owner.Pet pet18 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean19 = pet18.isNew();
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = petController2.processCreationForm(owner10, pet18, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(petList16);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test476");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str6 = owner0.getCity();
        owner0.setFirstName("<null>");
        java.lang.String str9 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit11 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "<null>" + "'", str9, "<null>");
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test477");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getFirstName();
        owner5.setFirstName("<null>");
        owner5.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Visit visit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner5.addVisit((java.lang.Integer) (-1), visit16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test478");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str20 = owner19.getAddress();
        java.lang.String str21 = owner19.getTelephone();
        java.lang.String str22 = owner19.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet23 = new org.springframework.samples.petclinic.owner.Pet();
        pet23.setName("hi!");
        java.time.LocalDate localDate26 = pet23.getBirthDate();
        java.time.LocalDate localDate27 = null;
        pet23.setBirthDate(localDate27);
        org.springframework.samples.petclinic.owner.PetType petType29 = null;
        pet23.setType(petType29);
        java.lang.String str31 = pet23.toString();
        owner19.addPet(pet23);
        java.lang.String str33 = owner19.getLastName();
        org.springframework.ui.ModelMap modelMap34 = null;
        java.lang.String str35 = petController2.initCreationForm(owner19, modelMap34);
        java.lang.String str36 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner37 = new org.springframework.samples.petclinic.owner.Owner();
        owner37.setLastName("hi!");
        java.lang.String str40 = owner37.toString();
        java.lang.String str41 = owner37.getTelephone();
        java.lang.String str42 = owner37.getCity();
        java.lang.String str43 = owner37.getAddress();
        owner37.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet47 = owner37.getPet((java.lang.Integer) 0);
        owner37.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet50 = new org.springframework.samples.petclinic.owner.Pet();
        pet50.setName("hi!");
        java.time.LocalDate localDate53 = pet50.getBirthDate();
        java.time.LocalDate localDate54 = null;
        pet50.setBirthDate(localDate54);
        pet50.setName("pets/createOrUpdatePetForm");
        pet50.setId((java.lang.Integer) 1);
        org.springframework.validation.BindingResult bindingResult60 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes61 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str62 = petController2.processCreationForm(owner37, pet50, bindingResult60, redirectAttributes61);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(localDate26);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi!" + "'", str31, "hi!");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "pets/createOrUpdatePetForm" + "'", str35, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNull(pet47);
        org.junit.Assert.assertNull(localDate53);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test479");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getTelephone();
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test480");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList4 = owner0.getPets();
        java.lang.String str5 = owner0.toString();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 10);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test481");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test482");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet7 = new org.springframework.samples.petclinic.owner.Pet();
        pet7.setName("hi!");
        java.time.LocalDate localDate10 = pet7.getBirthDate();
        java.time.LocalDate localDate11 = null;
        pet7.setBirthDate(localDate11);
        pet7.setName("hi!");
        owner0.addPet(pet7);
        java.lang.String str16 = owner0.getFirstName();
        org.junit.Assert.assertNull(localDate10);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test483");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        owner0.setFirstName("<null>");
        java.lang.String str12 = owner0.getFirstName();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test484");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getFirstName();
        owner5.setFirstName("<null>");
        boolean boolean13 = owner5.isNew();
        owner5.setLastName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test485");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet((java.lang.Integer) 10);
        java.lang.String str14 = owner4.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner4.getPet("<null>");
        owner4.setCity("pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test486");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        java.lang.String str10 = petController2.initUpdateForm();
        java.lang.Class<?> wildcardClass11 = petController2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test487");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str5 = owner4.getAddress();
        owner4.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner4, modelMap8);
        owner4.setLastName("");
        owner4.setCity("pets/createOrUpdatePetForm");
        java.lang.String str14 = owner4.getTelephone();
        owner4.setAddress("hi!");
        java.lang.String str17 = owner4.getLastName();
        java.lang.String str18 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test488");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        owner22.setTelephone("hi!");
        java.lang.String str25 = owner22.getAddress();
        java.lang.String str26 = owner22.getTelephone();
        owner22.setTelephone("");
        java.lang.String str29 = owner22.getCity();
        java.lang.String str30 = owner22.getFirstName();
        org.springframework.ui.ModelMap modelMap31 = null;
        java.lang.String str32 = petController2.initCreationForm(owner22, modelMap31);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet35 = petController2.findPet((int) '4', (java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "pets/createOrUpdatePetForm" + "'", str32, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test489");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        owner0.setId((java.lang.Integer) 100);
        owner0.setAddress("<null>");
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test490");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str4 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner7.getPet((java.lang.Integer) 10);
        java.lang.String str10 = owner7.getAddress();
        owner7.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        java.lang.String str14 = owner7.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setName("hi!");
        java.lang.String str18 = pet15.toString();
        java.lang.String str19 = pet15.toString();
        java.lang.Integer int20 = pet15.getId();
        owner7.addPet(pet15);
        java.lang.String str22 = pet15.getName();
        owner0.addPet(pet15);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList24 = owner0.getPets();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertNotNull(petList24);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test491");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository4 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository5 = null;
        org.springframework.samples.petclinic.owner.PetController petController6 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository4, petTypeRepository5);
        java.lang.String str7 = petController6.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str9 = owner8.getAddress();
        owner8.setLastName("hi!");
        org.springframework.ui.ModelMap modelMap12 = null;
        java.lang.String str13 = petController6.initCreationForm(owner8, modelMap12);
        owner8.setLastName("");
        java.lang.String str16 = owner8.getCity();
        org.springframework.ui.ModelMap modelMap17 = null;
        java.lang.String str18 = petController2.initCreationForm(owner8, modelMap17);
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.ui.ModelMap modelMap20 = null;
        java.lang.String str21 = petController2.initCreationForm(owner19, modelMap20);
        org.springframework.samples.petclinic.owner.Owner owner22 = new org.springframework.samples.petclinic.owner.Owner();
        owner22.setTelephone("hi!");
        java.lang.String str25 = owner22.getAddress();
        java.lang.String str26 = owner22.getTelephone();
        owner22.setTelephone("");
        java.lang.String str29 = owner22.getCity();
        java.lang.String str30 = owner22.getFirstName();
        org.springframework.ui.ModelMap modelMap31 = null;
        java.lang.String str32 = petController2.initCreationForm(owner22, modelMap31);
        org.springframework.samples.petclinic.owner.Owner owner33 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet35 = owner33.getPet((java.lang.Integer) 10);
        java.lang.String str36 = owner33.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList37 = owner33.getPets();
        org.springframework.samples.petclinic.owner.Pet pet38 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean39 = pet38.isNew();
        java.lang.String str40 = pet38.getName();
        java.lang.String str41 = pet38.getName();
        pet38.setId((java.lang.Integer) 0);
        pet38.setName("<null>");
        pet38.setId((java.lang.Integer) 10);
        owner33.addPet(pet38);
        org.springframework.ui.ModelMap modelMap49 = null;
        java.lang.String str50 = petController2.initCreationForm(owner33, modelMap49);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdatePetForm" + "'", str21, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "pets/createOrUpdatePetForm" + "'", str32, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNotNull(petList37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNull(str40);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "pets/createOrUpdatePetForm" + "'", str50, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test492");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        owner0.setCity("<null>");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test493");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner5.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap8 = null;
        java.lang.String str9 = petController2.initCreationForm(owner5, modelMap8);
        java.lang.String str10 = owner5.getLastName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test494");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        pet0.setName("<null>");
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        org.junit.Assert.assertNull(localDate1);
        org.junit.Assert.assertNull(localDate6);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test495");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        boolean boolean5 = pet0.isNew();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        org.springframework.samples.petclinic.owner.PetType petType8 = pet0.getType();
        org.springframework.samples.petclinic.owner.Visit visit9 = null;
        pet0.addVisit(visit9);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNull(petType8);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test496");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("<null>");
        pet0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.PetType petType10 = pet0.getType();
        java.lang.String str11 = pet0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(petType10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test497");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        pet0.setName("<null>");
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet0.addVisit(visit8);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test498");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("<null>");
        owner0.setAddress("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test499");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        boolean boolean5 = owner0.isNew();
        owner0.setFirstName("");
        owner0.setAddress("<null>");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest0.test500");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("hi!");
        owner0.setFirstName("hi!");
        owner0.setFirstName("pets/createOrUpdatePetForm");
        owner0.setAddress("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet10 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int11 = pet10.getId();
        pet10.setName("");
        java.time.LocalDate localDate14 = pet10.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection15 = pet10.getVisits();
        owner0.addPet(pet10);
        boolean boolean17 = pet10.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(localDate14);
        org.junit.Assert.assertNotNull(visitCollection15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }
}

