package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class PetControllerRandoopTest1 {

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
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test501");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        java.lang.String str7 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder8 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdatePetForm" + "'", str7, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test502");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.Integer int5 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test503");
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
        owner4.setCity("hi!");
        owner4.setFirstName("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test504");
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
        boolean boolean20 = pet19.isNew();
        java.lang.Integer int21 = pet19.getId();
        java.lang.String str22 = pet19.getName();
        owner0.addPet(pet19);
        org.springframework.samples.petclinic.owner.Visit visit24 = null;
        pet19.addVisit(visit24);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertNull(petType16);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test505");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test506");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test507");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdatePetForm", true);
        java.lang.String str11 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Visit visit13 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test508");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test509");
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
        org.springframework.samples.petclinic.owner.PetType petType16 = pet8.getType();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertNull(petType16);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test510");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        java.lang.String str3 = pet0.toString();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "<null>" + "'", str3, "<null>");
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test511");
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
        org.springframework.samples.petclinic.owner.Pet pet44 = owner35.getPet("<null>", true);
        owner35.setLastName("pets/createOrUpdatePetForm");
        org.springframework.ui.ModelMap modelMap47 = null;
        java.lang.String str48 = petController2.initCreationForm(owner35, modelMap47);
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
        org.junit.Assert.assertNull(pet44);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "pets/createOrUpdatePetForm" + "'", str48, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test512");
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
        java.lang.String str22 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet25 = petController2.findPet((int) (byte) 1, (java.lang.Integer) 100);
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "pets/createOrUpdatePetForm" + "'", str22, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test513");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        pet0.setName("hi!");
        java.lang.String str8 = pet0.getName();
        java.time.LocalDate localDate9 = null;
        pet0.setBirthDate(localDate9);
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test514");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str6 = owner0.getCity();
        java.lang.String str7 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test515");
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
        java.time.LocalDate localDate14 = pet4.getBirthDate();
        java.time.LocalDate localDate15 = pet4.getBirthDate();
        java.time.LocalDate localDate16 = pet4.getBirthDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate7);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(localDate14);
        org.junit.Assert.assertNull(localDate15);
        org.junit.Assert.assertNull(localDate16);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test516");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test517");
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
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(petList4);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test518");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        java.lang.String str5 = owner0.getAddress();
        owner0.setCity("pets/createOrUpdatePetForm");
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test519");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Pet pet9 = petController2.findPet((-1), (java.lang.Integer) (-1));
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
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test520");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) 100);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.Class<?> wildcardClass8 = owner0.getClass();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test521");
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
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) (-1));
        owner4.setFirstName("hi!");
        java.lang.String str17 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test522");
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
        java.lang.String str13 = owner4.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test523");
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
        org.springframework.samples.petclinic.owner.Owner owner42 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str43 = owner42.getAddress();
        owner42.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList46 = owner42.getPets();
        java.lang.String str47 = owner42.toString();
        owner42.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet51 = owner42.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap52 = null;
        java.lang.String str53 = petController2.initCreationForm(owner42, modelMap52);
        org.springframework.samples.petclinic.owner.Owner owner54 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet56 = owner54.getPet((java.lang.Integer) 10);
        java.lang.String str57 = owner54.getAddress();
        owner54.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList60 = owner54.getPets();
        java.lang.Integer int61 = owner54.getId();
        java.lang.String str62 = owner54.getTelephone();
        java.lang.String str63 = owner54.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet64 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int65 = pet64.getId();
        pet64.setId((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.PetType petType68 = pet64.getType();
        org.springframework.validation.BindingResult bindingResult69 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes70 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str71 = petController2.processUpdateForm(owner54, pet64, bindingResult69, redirectAttributes70);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "pets/createOrUpdatePetForm" + "'", str41, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNotNull(petList46);
        org.junit.Assert.assertNull(pet51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "pets/createOrUpdatePetForm" + "'", str53, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet56);
        org.junit.Assert.assertNull(str57);
        org.junit.Assert.assertNotNull(petList60);
        org.junit.Assert.assertNull(int61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "" + "'", str62, "");
        org.junit.Assert.assertNull(str63);
        org.junit.Assert.assertNull(int65);
        org.junit.Assert.assertNull(petType68);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test524");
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
        java.lang.Integer int20 = owner10.getId();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int20);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test525");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.time.LocalDate localDate9 = pet0.getBirthDate();
        pet0.setName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.PetType petType12 = pet0.getType();
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(localDate9);
        org.junit.Assert.assertNull(petType12);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test526");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.getAddress();
        java.lang.String str2 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(petList6);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test527");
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
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean16 = pet15.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection17 = pet15.getVisits();
        java.time.LocalDate localDate18 = null;
        pet15.setBirthDate(localDate18);
        owner4.addPet(pet15);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(visitCollection17);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test528");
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
        java.lang.String str19 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner20 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str21 = owner20.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet23 = owner20.getPet("pets/createOrUpdatePetForm");
        java.lang.String str24 = owner20.getTelephone();
        owner20.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Owner owner27 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet29 = owner27.getPet((java.lang.Integer) 10);
        java.lang.String str30 = owner27.getAddress();
        owner27.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList33 = owner27.getPets();
        java.lang.String str34 = owner27.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet35 = new org.springframework.samples.petclinic.owner.Pet();
        pet35.setName("hi!");
        java.lang.String str38 = pet35.toString();
        java.lang.String str39 = pet35.toString();
        java.lang.Integer int40 = pet35.getId();
        owner27.addPet(pet35);
        java.lang.String str42 = pet35.getName();
        owner20.addPet(pet35);
        java.lang.String str44 = owner20.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet45 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean46 = pet45.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection47 = pet45.getVisits();
        pet45.setName("pets/createOrUpdatePetForm");
        org.springframework.validation.BindingResult bindingResult50 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes51 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str52 = petController2.processUpdateForm(owner20, pet45, bindingResult50, redirectAttributes51);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "pets/createOrUpdatePetForm" + "'", str19, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(pet23);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(pet29);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNotNull(petList33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "hi!" + "'", str39, "hi!");
        org.junit.Assert.assertNull(int40);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "hi!" + "'", str42, "hi!");
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(visitCollection47);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test529");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.Integer int4 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(int4);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test530");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        java.lang.String str4 = pet0.toString();
        org.springframework.samples.petclinic.owner.PetType petType5 = null;
        pet0.setType(petType5);
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test531");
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
            org.springframework.samples.petclinic.owner.Pet pet39 = petController2.findPet((int) '#', (java.lang.Integer) 100);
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "pets/createOrUpdatePetForm" + "'", str36, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test532");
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
        org.springframework.samples.petclinic.owner.Owner owner38 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet40 = owner38.getPet((java.lang.Integer) 10);
        java.lang.String str41 = owner38.getAddress();
        owner38.setTelephone("");
        java.lang.String str44 = owner38.getCity();
        owner38.setFirstName("<null>");
        java.lang.String str47 = owner38.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet48 = new org.springframework.samples.petclinic.owner.Pet();
        pet48.setName("hi!");
        java.time.LocalDate localDate51 = pet48.getBirthDate();
        java.time.LocalDate localDate52 = null;
        pet48.setBirthDate(localDate52);
        org.springframework.samples.petclinic.owner.PetType petType54 = null;
        pet48.setType(petType54);
        org.springframework.validation.BindingResult bindingResult56 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes57 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str58 = petController2.processUpdateForm(owner38, pet48, bindingResult56, redirectAttributes57);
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
        org.junit.Assert.assertNull(pet40);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNull(localDate51);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test533");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdatePetForm");
        java.lang.String str10 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean12 = pet11.isNew();
        owner0.addPet(pet11);
        owner0.setTelephone("");
        java.lang.String str16 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test534");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.toString();
        owner0.setCity("");
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test535");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet("");
        java.lang.String str5 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test536");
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
        owner5.setCity("hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test537");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository1 = null;
        org.springframework.samples.petclinic.owner.PetController petController2 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository0, petTypeRepository1);
        java.lang.String str3 = petController2.initUpdateForm();
        java.lang.String str4 = petController2.initUpdateForm();
        java.lang.String str5 = petController2.initUpdateForm();
        java.lang.String str6 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("hi!");
        java.lang.String str10 = owner7.toString();
        java.lang.String str11 = owner7.getTelephone();
        java.lang.String str12 = owner7.getCity();
        java.lang.String str13 = owner7.getAddress();
        owner7.setLastName("");
        org.springframework.ui.ModelMap modelMap16 = null;
        java.lang.String str17 = petController2.initCreationForm(owner7, modelMap16);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdatePetForm" + "'", str5, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdatePetForm" + "'", str6, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test538");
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
        java.lang.String str14 = owner4.getAddress();
        owner4.setLastName("hi!");
        java.lang.Class<?> wildcardClass17 = owner4.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test539");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        pet0.setName("");
        java.lang.String str6 = pet0.toString();
        org.springframework.samples.petclinic.owner.PetType petType7 = null;
        pet0.setType(petType7);
        java.lang.String str9 = pet0.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test540");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.Integer int7 = owner0.getId();
        java.lang.String str8 = owner0.getTelephone();
        java.lang.String str9 = owner0.getAddress();
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test541");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.lang.String str7 = owner0.getAddress();
        owner0.setFirstName("");
        owner0.setLastName("<null>");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test542");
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
        java.lang.String str21 = owner4.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit23 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner4.addVisit((java.lang.Integer) 100, visit23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test543");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(visitCollection5);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test544");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setFirstName("<null>");
        owner0.setTelephone("<null>");
        owner0.setFirstName("<null>");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        java.lang.String str12 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "<null>" + "'", str12, "<null>");
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test545");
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
        java.lang.Integer int13 = pet8.getId();
        java.lang.String str14 = pet8.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(petType10);
        org.junit.Assert.assertNull(petType11);
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "<null>" + "'", str14, "<null>");
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test546");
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
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner5.getPets();
        owner5.setId((java.lang.Integer) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(petList11);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test547");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        pet0.setName("pets/createOrUpdatePetForm");
        pet0.setId((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        pet0.addVisit(visit10);
        org.junit.Assert.assertNull(localDate3);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test548");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.time.LocalDate localDate2 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.Visit visit3 = null;
        pet0.addVisit(visit3);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(localDate2);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test549");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        java.lang.String str3 = pet0.getName();
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate4);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test550");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        java.lang.String str3 = pet0.getName();
        org.springframework.samples.petclinic.owner.PetType petType4 = null;
        pet0.setType(petType4);
        org.springframework.samples.petclinic.owner.Visit visit6 = null;
        pet0.addVisit(visit6);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test551");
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
        java.lang.String str13 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder14 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdatePetForm" + "'", str11, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdatePetForm" + "'", str12, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test552");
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
        java.lang.String str13 = owner5.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test553");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        owner0.setCity("");
        java.lang.String str5 = owner0.getFirstName();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test554");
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
        org.springframework.samples.petclinic.owner.Owner owner42 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str43 = owner42.getAddress();
        owner42.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList46 = owner42.getPets();
        java.lang.String str47 = owner42.toString();
        owner42.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet51 = owner42.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap52 = null;
        java.lang.String str53 = petController2.initCreationForm(owner42, modelMap52);
        java.lang.String str54 = petController2.initUpdateForm();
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
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNotNull(petList46);
        org.junit.Assert.assertNull(pet51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "pets/createOrUpdatePetForm" + "'", str53, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "pets/createOrUpdatePetForm" + "'", str54, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test555");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        java.lang.String str5 = pet0.toString();
        java.time.LocalDate localDate6 = null;
        pet0.setBirthDate(localDate6);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "<null>" + "'", str5, "<null>");
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test556");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("hi!");
        java.time.LocalDate localDate7 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.Visit visit8 = null;
        pet0.addVisit(visit8);
        boolean boolean10 = pet0.isNew();
        org.junit.Assert.assertNull(localDate7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test557");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.time.LocalDate localDate1 = pet0.getBirthDate();
        pet0.setName("<null>");
        java.lang.String str4 = pet0.getName();
        boolean boolean5 = pet0.isNew();
        boolean boolean6 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        pet0.addVisit(visit7);
        org.junit.Assert.assertNull(localDate1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "<null>" + "'", str4, "<null>");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test558");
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
        java.time.LocalDate localDate13 = pet8.getBirthDate();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection14 = pet8.getVisits();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(petType10);
        org.junit.Assert.assertNull(petType11);
        org.junit.Assert.assertNull(localDate13);
        org.junit.Assert.assertNotNull(visitCollection14);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test559");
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
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) (-1));
        owner4.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit18 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner4.addVisit((java.lang.Integer) 10, visit18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test560");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str9 = owner0.getLastName();
        java.lang.String str10 = owner0.getAddress();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test561");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        pet0.setName("");
        java.time.LocalDate localDate4 = pet0.getBirthDate();
        pet0.setName("pets/createOrUpdatePetForm");
        java.time.LocalDate localDate7 = pet0.getBirthDate();
        pet0.setId((java.lang.Integer) 100);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate4);
        org.junit.Assert.assertNull(localDate7);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test562");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getFirstName();
        owner0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test563");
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
        owner43.setTelephone("hi!");
        owner43.setCity("");
        java.lang.String str48 = owner43.getFirstName();
        org.springframework.samples.petclinic.owner.Owner owner49 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet51 = owner49.getPet((java.lang.Integer) 10);
        java.lang.String str52 = owner49.getAddress();
        owner49.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet56 = owner49.getPet((java.lang.Integer) 10);
        java.lang.String str57 = owner49.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList58 = owner49.getPets();
        org.springframework.samples.petclinic.owner.Pet pet59 = new org.springframework.samples.petclinic.owner.Pet();
        pet59.setName("hi!");
        java.lang.String str62 = pet59.toString();
        java.lang.String str63 = pet59.toString();
        java.lang.Integer int64 = pet59.getId();
        pet59.setId((java.lang.Integer) 1);
        owner49.addPet(pet59);
        java.lang.String str68 = pet59.toString();
        org.springframework.validation.BindingResult bindingResult69 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes70 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str71 = petController2.processUpdateForm(owner43, pet59, bindingResult69, redirectAttributes70);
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
        org.junit.Assert.assertNull(str48);
        org.junit.Assert.assertNull(pet51);
        org.junit.Assert.assertNull(str52);
        org.junit.Assert.assertNull(pet56);
        org.junit.Assert.assertNull(str57);
        org.junit.Assert.assertNotNull(petList58);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "hi!" + "'", str62, "hi!");
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "hi!" + "'", str63, "hi!");
        org.junit.Assert.assertNull(int64);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "hi!" + "'", str68, "hi!");
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test564");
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
        org.springframework.samples.petclinic.owner.Owner owner42 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str43 = owner42.getAddress();
        owner42.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList46 = owner42.getPets();
        java.lang.String str47 = owner42.toString();
        owner42.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet51 = owner42.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap52 = null;
        java.lang.String str53 = petController2.initCreationForm(owner42, modelMap52);
        java.lang.String str54 = owner42.getCity();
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
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNotNull(petList46);
        org.junit.Assert.assertNull(pet51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "pets/createOrUpdatePetForm" + "'", str53, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str54);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test565");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getAddress();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test566");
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
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setId((java.lang.Integer) (-1));
        pet15.setId((java.lang.Integer) 0);
        pet15.setName("hi!");
        java.time.LocalDate localDate22 = pet15.getBirthDate();
        org.springframework.samples.petclinic.owner.Visit visit23 = null;
        pet15.addVisit(visit23);
        owner4.addPet(pet15);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(localDate22);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test567");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("pets/createOrUpdatePetForm", false);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test568");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("<null>", true);
        owner0.setLastName("pets/createOrUpdatePetForm");
        java.lang.String str12 = owner0.toString();
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test569");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test570");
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
        java.lang.String str11 = pet0.toString();
        pet0.setName("");
        org.springframework.samples.petclinic.owner.Visit visit14 = null;
        pet0.addVisit(visit14);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(localDate8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "<null>" + "'", str11, "<null>");
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test571");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        owner0.setLastName("<null>");
        java.lang.String str6 = owner0.getAddress();
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test572");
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
        java.lang.String str16 = owner4.getFirstName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test573");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdatePetForm" + "'", str8, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test574");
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
            org.springframework.samples.petclinic.owner.Owner owner26 = petController2.findOwner((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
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
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test575");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection2 = pet0.getVisits();
        pet0.setName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Visit visit5 = null;
        pet0.addVisit(visit5);
        org.springframework.samples.petclinic.owner.Visit visit7 = null;
        pet0.addVisit(visit7);
        java.lang.String str9 = pet0.getName();
        java.lang.String str10 = pet0.getName();
        java.time.LocalDate localDate11 = null;
        pet0.setBirthDate(localDate11);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(visitCollection2);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdatePetForm" + "'", str10, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test576");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        org.springframework.samples.petclinic.owner.PetType petType2 = pet0.getType();
        java.time.LocalDate localDate3 = null;
        pet0.setBirthDate(localDate3);
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        java.lang.String str6 = pet0.getName();
        java.lang.String str7 = pet0.getName();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection8 = pet0.getVisits();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(petType2);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(visitCollection8);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test577");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection3 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection5 = pet0.getVisits();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection6 = pet0.getVisits();
        org.junit.Assert.assertNotNull(visitCollection3);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNotNull(visitCollection5);
        org.junit.Assert.assertNotNull(visitCollection6);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test578");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test579");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        java.lang.String str10 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("<null>", true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test580");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        java.lang.Integer int5 = owner0.getId();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test581");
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
        owner0.setAddress("<null>");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test582");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("<null>");
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test583");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.time.LocalDate localDate3 = pet0.getBirthDate();
        java.time.LocalDate localDate4 = null;
        pet0.setBirthDate(localDate4);
        org.springframework.samples.petclinic.owner.PetType petType6 = null;
        pet0.setType(petType6);
        java.lang.String str8 = pet0.toString();
        java.time.LocalDate localDate9 = pet0.getBirthDate();
        pet0.setName("pets/createOrUpdatePetForm");
        java.lang.Integer int12 = pet0.getId();
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(localDate3);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(localDate9);
        org.junit.Assert.assertNull(int12);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test584");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        pet0.setName("");
        java.lang.String str4 = pet0.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test585");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) 100);
        boolean boolean3 = pet0.isNew();
        org.springframework.samples.petclinic.owner.Visit visit4 = null;
        pet0.addVisit(visit4);
        java.time.LocalDate localDate6 = pet0.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType7 = null;
        pet0.setType(petType7);
        pet0.setName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(localDate6);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test586");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdatePetForm");
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test587");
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
        java.lang.String str25 = petController2.initUpdateForm();
        org.springframework.web.bind.WebDataBinder webDataBinder26 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "pets/createOrUpdatePetForm" + "'", str24, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "pets/createOrUpdatePetForm" + "'", str25, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test588");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet3 = owner0.getPet("hi!");
        java.lang.String str4 = owner0.getCity();
        owner0.setAddress("");
        owner0.setTelephone("hi!");
        java.lang.String str9 = owner0.getCity();
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test589");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean1 = pet0.isNew();
        java.lang.String str2 = pet0.getName();
        boolean boolean3 = pet0.isNew();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection4 = pet0.getVisits();
        java.lang.String str5 = pet0.getName();
        java.util.Collection<org.springframework.samples.petclinic.owner.Visit> visitCollection6 = pet0.getVisits();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(visitCollection4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(visitCollection6);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test590");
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
        java.lang.String str13 = petController2.initUpdateForm();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository14 = null;
        org.springframework.samples.petclinic.owner.PetTypeRepository petTypeRepository15 = null;
        org.springframework.samples.petclinic.owner.PetController petController16 = new org.springframework.samples.petclinic.owner.PetController(ownerRepository14, petTypeRepository15);
        java.lang.String str17 = petController16.initUpdateForm();
        java.lang.String str18 = petController16.initUpdateForm();
        org.springframework.samples.petclinic.owner.Owner owner19 = new org.springframework.samples.petclinic.owner.Owner();
        owner19.setLastName("hi!");
        java.lang.String str22 = owner19.toString();
        owner19.setFirstName("<null>");
        owner19.setTelephone("<null>");
        owner19.setFirstName("<null>");
        java.lang.String str29 = owner19.toString();
        org.springframework.ui.ModelMap modelMap30 = null;
        java.lang.String str31 = petController16.initCreationForm(owner19, modelMap30);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList32 = owner19.getPets();
        org.springframework.samples.petclinic.owner.Pet pet33 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean34 = pet33.isNew();
        java.lang.String str35 = pet33.getName();
        java.lang.String str36 = pet33.getName();
        pet33.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit39 = null;
        pet33.addVisit(visit39);
        java.time.LocalDate localDate41 = pet33.getBirthDate();
        org.springframework.samples.petclinic.owner.PetType petType42 = null;
        pet33.setType(petType42);
        java.time.LocalDate localDate44 = null;
        pet33.setBirthDate(localDate44);
        org.springframework.validation.BindingResult bindingResult46 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes47 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str48 = petController2.processCreationForm(owner19, pet33, bindingResult46, redirectAttributes47);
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
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdatePetForm" + "'", str13, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "pets/createOrUpdatePetForm" + "'", str18, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdatePetForm" + "'", str31, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList32);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNull(localDate41);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test591");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) 100);
        owner0.setTelephone("hi!");
        owner0.setAddress("<null>");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test592");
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
        org.springframework.samples.petclinic.owner.Pet pet13 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int14 = pet13.getId();
        org.springframework.samples.petclinic.owner.PetType petType15 = pet13.getType();
        owner4.addPet(pet13);
        java.lang.String str17 = owner4.getAddress();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertNull(petType15);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test593");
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
        org.springframework.samples.petclinic.owner.Owner owner18 = new org.springframework.samples.petclinic.owner.Owner();
        owner18.setLastName("hi!");
        java.lang.String str21 = owner18.toString();
        java.lang.String str22 = owner18.toString();
        owner18.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList25 = owner18.getPets();
        owner18.setTelephone("<null>");
        java.lang.String str28 = owner18.toString();
        owner18.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet31 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int32 = pet31.getId();
        pet31.setName("");
        java.time.LocalDate localDate35 = pet31.getBirthDate();
        pet31.setName("pets/createOrUpdatePetForm");
        org.springframework.validation.BindingResult bindingResult38 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes39 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str40 = petController2.processUpdateForm(owner18, pet31, bindingResult38, redirectAttributes39);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdatePetForm" + "'", str4, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdatePetForm" + "'", str17, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNotNull(petList25);
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertNull(localDate35);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test594");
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
        owner4.setCity("<null>");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test595");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setId((java.lang.Integer) (-1));
        pet0.setId((java.lang.Integer) 0);
        pet0.setName("hi!");
        java.time.LocalDate localDate7 = null;
        pet0.setBirthDate(localDate7);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test596");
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
        org.springframework.samples.petclinic.owner.Pet pet14 = owner4.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test597");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet2 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str3 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet6 = new org.springframework.samples.petclinic.owner.Pet();
        boolean boolean7 = pet6.isNew();
        pet6.setName("hi!");
        owner0.addPet(pet6);
        org.junit.Assert.assertNull(pet2);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test598");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        pet0.setName("hi!");
        java.lang.String str3 = pet0.toString();
        java.lang.String str4 = pet0.toString();
        java.lang.Integer int5 = pet0.getId();
        pet0.setId((java.lang.Integer) 1);
        pet0.setName("hi!");
        java.time.LocalDate localDate10 = null;
        pet0.setBirthDate(localDate10);
        pet0.setName("<null>");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test599");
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
        org.springframework.samples.petclinic.owner.Pet pet15 = new org.springframework.samples.petclinic.owner.Pet();
        pet15.setId((java.lang.Integer) (-1));
        pet15.setId((java.lang.Integer) 0);
        pet15.setName("hi!");
        owner4.addPet(pet15);
        java.time.LocalDate localDate23 = null;
        pet15.setBirthDate(localDate23);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test600");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setTelephone("hi!");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test601");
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
        java.lang.Integer int15 = owner0.getId();
        owner0.setFirstName("pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int15);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test602");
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
        java.lang.String str24 = owner0.getFirstName();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(pet3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(localDate12);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(str24);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test603");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int1 = pet0.getId();
        java.lang.Integer int2 = pet0.getId();
        java.lang.Integer int3 = pet0.getId();
        java.lang.Integer int4 = pet0.getId();
        pet0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.PetType petType7 = pet0.getType();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(int4);
        org.junit.Assert.assertNull(petType7);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test604");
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
        java.lang.String str21 = owner4.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet23 = owner4.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdatePetForm" + "'", str3, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdatePetForm" + "'", str9, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!" + "'", str19, "hi!");
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(pet23);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test605");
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
        java.lang.Integer int32 = owner24.getId();
        org.springframework.samples.petclinic.owner.Pet pet34 = owner24.getPet((java.lang.Integer) (-1));
        java.lang.Integer int35 = owner24.getId();
        org.springframework.samples.petclinic.owner.Pet pet36 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.Integer int37 = pet36.getId();
        pet36.setName("");
        java.time.LocalDate localDate40 = pet36.getBirthDate();
        boolean boolean41 = pet36.isNew();
        org.springframework.validation.BindingResult bindingResult42 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes43 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str44 = petController2.processUpdateForm(owner24, pet36, bindingResult42, redirectAttributes43);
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "pets/createOrUpdatePetForm" + "'", str23, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdatePetForm" + "'", str29, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertNull(pet34);
        org.junit.Assert.assertNull(int35);
        org.junit.Assert.assertNull(int37);
        org.junit.Assert.assertNull(localDate40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test606");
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
        org.springframework.samples.petclinic.owner.Owner owner42 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str43 = owner42.getAddress();
        owner42.setLastName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList46 = owner42.getPets();
        java.lang.String str47 = owner42.toString();
        owner42.setLastName("pets/createOrUpdatePetForm");
        org.springframework.samples.petclinic.owner.Pet pet51 = owner42.getPet((java.lang.Integer) 10);
        org.springframework.ui.ModelMap modelMap52 = null;
        java.lang.String str53 = petController2.initCreationForm(owner42, modelMap52);
        org.springframework.web.bind.WebDataBinder webDataBinder54 = null;
        // The following exception was thrown during execution in test generation
        try {
            petController2.initOwnerBinder(webDataBinder54);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "hi!" + "'", str33, "hi!");
        org.junit.Assert.assertNull(pet35);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "pets/createOrUpdatePetForm" + "'", str41, "pets/createOrUpdatePetForm");
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNotNull(petList46);
        org.junit.Assert.assertNull(pet51);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "pets/createOrUpdatePetForm" + "'", str53, "pets/createOrUpdatePetForm");
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test607");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.toString();
        java.lang.String str4 = owner0.getTelephone();
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        owner0.setFirstName("");
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "PetControllerRandoopTest1.test608");
        org.springframework.samples.petclinic.owner.Pet pet0 = new org.springframework.samples.petclinic.owner.Pet();
        java.lang.String str1 = pet0.toString();
        java.lang.Class<?> wildcardClass2 = pet0.getClass();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "<null>" + "'", str1, "<null>");
        org.junit.Assert.assertNotNull(wildcardClass2);
    }
}

