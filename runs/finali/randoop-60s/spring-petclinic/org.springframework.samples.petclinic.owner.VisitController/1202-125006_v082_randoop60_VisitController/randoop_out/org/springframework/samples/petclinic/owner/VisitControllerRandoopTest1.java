package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class VisitControllerRandoopTest1 {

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
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test501");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.toString();
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test502");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.lang.String str8 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap11 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit12 = visitController1.loadPetWithVisit((int) (byte) 10, (int) '4', strMap11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test503");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int11 = visit10.getId();
        visit10.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate14 = visit10.getDate();
        visit8.setDate(localDate14);
        org.springframework.samples.petclinic.owner.Visit visit16 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str17 = visit16.getDescription();
        visit16.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str21 = visit20.getDescription();
        visit20.setId((java.lang.Integer) 10);
        java.lang.String str24 = visit20.getDescription();
        java.time.LocalDate localDate25 = visit20.getDate();
        visit16.setDate(localDate25);
        visit8.setDate(localDate25);
        java.time.LocalDate localDate28 = visit8.getDate();
        visit0.setDate(localDate28);
        java.time.LocalDate localDate30 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNotNull(localDate14);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNotNull(localDate28);
        org.junit.Assert.assertNotNull(localDate30);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test504");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner7.addPet(pet10);
        java.lang.String str12 = owner7.getTelephone();
        owner7.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.Integer int15 = owner7.getId();
        owner7.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet20 = owner7.getPet("hi!", false);
        boolean boolean21 = owner7.isNew();
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str24 = visit23.getDescription();
        visit23.setDescription("hi!");
        visit23.setDescription("");
        org.springframework.samples.petclinic.owner.Visit visit29 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int30 = visit29.getId();
        java.lang.String str31 = visit29.getDescription();
        java.time.LocalDate localDate32 = visit29.getDate();
        visit23.setDate(localDate32);
        org.springframework.validation.BindingResult bindingResult34 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes35 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = visitController1.processNewVisitForm(owner7, (int) (short) 10, visit23, bindingResult34, redirectAttributes35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(pet20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(int30);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(localDate32);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test505");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test506");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit11 = visitController1.loadPetWithVisit(10, (int) (byte) -1, strMap10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test507");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.time.LocalDate localDate6 = visit0.getDate();
        java.lang.String str7 = visit0.getDescription();
        java.lang.String str8 = visit0.getDescription();
        java.lang.String str9 = visit0.getDescription();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test508");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit5 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int6 = visit5.getId();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        visit7.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate11 = visit7.getDate();
        visit5.setDate(localDate11);
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str18 = visit17.getDescription();
        visit17.setId((java.lang.Integer) 10);
        java.lang.String str21 = visit17.getDescription();
        java.time.LocalDate localDate22 = visit17.getDate();
        visit13.setDate(localDate22);
        visit5.setDate(localDate22);
        visit0.setDate(localDate22);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository26 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController27 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository26);
        java.lang.String str28 = visitController27.initNewVisitForm();
        java.lang.String str29 = visitController27.initNewVisitForm();
        java.time.LocalDate localDate30 = visitController27.minVisitDate();
        java.lang.String str31 = visitController27.initNewVisitForm();
        java.time.LocalDate localDate32 = visitController27.minVisitDate();
        visit0.setDate(localDate32);
        visit0.setDescription("hi!");
        java.time.LocalDate localDate36 = visit0.getDate();
        java.time.LocalDate localDate37 = visit0.getDate();
        java.lang.Class<?> wildcardClass38 = visit0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str28, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str29, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str31, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate32);
        org.junit.Assert.assertNotNull(localDate36);
        org.junit.Assert.assertNotNull(localDate37);
        org.junit.Assert.assertNotNull(wildcardClass38);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test509");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        java.lang.String str10 = owner0.getLastName();
        owner0.setAddress("hi!");
        owner0.setAddress("hi!");
        java.lang.String str15 = owner0.getFirstName();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test510");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        java.lang.String str8 = visit0.getDescription();
        java.lang.String str9 = visit0.getDescription();
        java.lang.String str10 = visit0.getDescription();
        visit0.setDescription("pets/createOrUpdateVisitForm");
        java.lang.String str13 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test511");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet18 = owner0.getPet("", true);
        org.springframework.samples.petclinic.owner.Pet pet19 = null;
        owner0.addPet(pet19);
        owner0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test512");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.lang.String str4 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner5 = new org.springframework.samples.petclinic.owner.Owner();
        owner5.setLastName("");
        owner5.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner5.addPet(pet10);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner5.getPet("", false);
        owner5.setLastName("");
        owner5.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet19 = null;
        owner5.addPet(pet19);
        owner5.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList23 = owner5.getPets();
        owner5.setId((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str28 = visit27.getDescription();
        visit27.setId((java.lang.Integer) 10);
        java.lang.String str31 = visit27.getDescription();
        java.time.LocalDate localDate32 = visit27.getDate();
        java.time.LocalDate localDate33 = visit27.getDate();
        visit27.setDescription("hi!");
        visit27.setId((java.lang.Integer) (-1));
        java.lang.String str38 = visit27.getDescription();
        org.springframework.validation.BindingResult bindingResult39 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes40 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str41 = visitController1.processNewVisitForm(owner5, 100, visit27, bindingResult39, redirectAttributes40);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNotNull(petList23);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNotNull(localDate32);
        org.junit.Assert.assertNotNull(localDate33);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test513");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        java.lang.String str5 = owner0.toString();
        owner0.setFirstName("hi!");
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test514");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getTelephone();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test515");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        owner8.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner8.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet16 = null;
        owner8.addPet(pet16);
        java.lang.String str18 = owner8.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int21 = visit20.getId();
        java.lang.String str22 = visit20.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str24 = visit23.getDescription();
        visit23.setDescription("hi!");
        visit23.setDescription("hi!");
        java.time.LocalDate localDate29 = visit23.getDate();
        visit20.setDate(localDate29);
        java.time.LocalDate localDate31 = visit20.getDate();
        org.springframework.validation.BindingResult bindingResult32 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes33 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str34 = visitController1.processNewVisitForm(owner8, (int) (short) 1, visit20, bindingResult32, redirectAttributes33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(localDate29);
        org.junit.Assert.assertNotNull(localDate31);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test516");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        java.lang.String str10 = owner0.getFirstName();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test517");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        boolean boolean14 = owner0.isNew();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test518");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.String str11 = owner0.getFirstName();
        boolean boolean12 = owner0.isNew();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test519");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet18 = owner0.getPet("", true);
        java.lang.String str19 = owner0.getAddress();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test520");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 1);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test521");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate8 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate8);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test522");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test523");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("");
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test524");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = visit0.getDate();
        java.time.LocalDate localDate5 = visit0.getDate();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository6 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController7 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository6);
        java.lang.String str8 = visitController7.initNewVisitForm();
        java.time.LocalDate localDate9 = visitController7.minVisitDate();
        visit0.setDate(localDate9);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository11 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController12 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository11);
        java.lang.String str13 = visitController12.initNewVisitForm();
        java.lang.String str14 = visitController12.initNewVisitForm();
        java.time.LocalDate localDate15 = visitController12.minVisitDate();
        visit0.setDate(localDate15);
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int18 = visit17.getId();
        visit17.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate21 = visit17.getDate();
        java.time.LocalDate localDate22 = visit17.getDate();
        java.time.LocalDate localDate23 = visit17.getDate();
        visit0.setDate(localDate23);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str14, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertNotNull(localDate21);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNotNull(localDate23);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test525");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.Class<?> wildcardClass5 = visitController1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test526");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str7 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm");
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test527");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str4 = owner0.getTelephone();
        owner0.setCity("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test528");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        java.lang.String str2 = visit0.getDescription();
        java.lang.String str3 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test529");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setFirstName("hi!");
        owner0.setFirstName("hi!");
        java.lang.String str16 = owner0.getLastName();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test530");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet18 = owner0.getPet("hi!", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int19 = pet18.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test531");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate1 = null;
        visit0.setDate(localDate1);
        java.time.LocalDate localDate3 = null;
        visit0.setDate(localDate3);
        org.springframework.samples.petclinic.owner.Visit visit5 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int6 = visit5.getId();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        visit7.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate11 = visit7.getDate();
        visit5.setDate(localDate11);
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str18 = visit17.getDescription();
        visit17.setId((java.lang.Integer) 10);
        java.lang.String str21 = visit17.getDescription();
        java.time.LocalDate localDate22 = visit17.getDate();
        visit13.setDate(localDate22);
        visit5.setDate(localDate22);
        java.time.LocalDate localDate25 = visit5.getDate();
        visit0.setDate(localDate25);
        java.time.LocalDate localDate27 = visit0.getDate();
        java.lang.Class<?> wildcardClass28 = visit0.getClass();
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNotNull(localDate27);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test532");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test533");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test534");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.Integer int8 = owner0.getId();
        boolean boolean9 = owner0.isNew();
        java.lang.String str10 = owner0.getAddress();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test535");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("", true);
        java.lang.String str14 = owner8.getLastName();
        java.lang.String str15 = owner8.getLastName();
        java.lang.String str16 = owner8.getFirstName();
        boolean boolean17 = owner8.isNew();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        visit19.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate23 = visit19.getDate();
        java.time.LocalDate localDate24 = visit19.getDate();
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = visitController1.processNewVisitForm(owner8, 100, visit19, bindingResult25, redirectAttributes26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNotNull(localDate24);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test536");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 100);
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test537");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        java.lang.String str8 = visit0.getDescription();
        java.lang.Integer int9 = visit0.getId();
        java.time.LocalDate localDate10 = visit0.getDate();
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str12 = visit11.getDescription();
        visit11.setId((java.lang.Integer) 10);
        java.lang.String str15 = visit11.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit16 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int17 = visit16.getId();
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int19 = visit18.getId();
        visit18.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate22 = visit18.getDate();
        visit16.setDate(localDate22);
        org.springframework.samples.petclinic.owner.Visit visit24 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str25 = visit24.getDescription();
        visit24.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit28 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str29 = visit28.getDescription();
        visit28.setId((java.lang.Integer) 10);
        java.lang.String str32 = visit28.getDescription();
        java.time.LocalDate localDate33 = visit28.getDate();
        visit24.setDate(localDate33);
        visit16.setDate(localDate33);
        visit11.setDate(localDate33);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository37 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController38 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository37);
        java.lang.String str39 = visitController38.initNewVisitForm();
        java.lang.String str40 = visitController38.initNewVisitForm();
        java.time.LocalDate localDate41 = visitController38.minVisitDate();
        java.lang.String str42 = visitController38.initNewVisitForm();
        java.time.LocalDate localDate43 = visitController38.minVisitDate();
        visit11.setDate(localDate43);
        visit0.setDate(localDate43);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate10);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNotNull(localDate33);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str39, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str40, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str42, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate43);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test538");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        java.lang.String str10 = owner0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test539");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        owner0.setFirstName("");
        boolean boolean13 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test540");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getLastName();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int14 = visit13.getId();
        visit13.setId((java.lang.Integer) 0);
        java.lang.String str17 = visit13.getDescription();
        visit13.setDescription("hi!");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test541");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner8.addPet(pet11);
        java.lang.String str13 = owner8.getCity();
        owner8.setLastName("");
        java.lang.String str16 = owner8.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int19 = visit18.getId();
        visit18.setId((java.lang.Integer) 0);
        java.lang.String str22 = visit18.getDescription();
        visit18.setDescription("hi!");
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = visitController1.processNewVisitForm(owner8, (int) (byte) 10, visit18, bindingResult25, redirectAttributes26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test542");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.lang.String str13 = owner0.getAddress();
        java.lang.Class<?> wildcardClass14 = owner0.getClass();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test543");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.getTelephone();
        owner0.setCity("");
        java.lang.String str13 = owner0.getLastName();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test544");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test545");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        boolean boolean6 = owner0.isNew();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test546");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) 'a', (int) ' ', strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test547");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        java.lang.String str13 = owner0.getFirstName();
        owner0.setLastName("hi!");
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test548");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner6.addPet(pet9);
        java.lang.Integer int11 = owner6.getId();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner6.getPet((java.lang.Integer) 1);
        owner6.setAddress("hi!");
        java.lang.String str16 = owner6.toString();
        java.lang.String str17 = owner6.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet18 = null;
        owner6.addPet(pet18);
        org.springframework.samples.petclinic.owner.Pet pet22 = owner6.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit24 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate25 = null;
        visit24.setDate(localDate25);
        java.time.LocalDate localDate27 = null;
        visit24.setDate(localDate27);
        org.springframework.samples.petclinic.owner.Visit visit29 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int30 = visit29.getId();
        org.springframework.samples.petclinic.owner.Visit visit31 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int32 = visit31.getId();
        visit31.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate35 = visit31.getDate();
        visit29.setDate(localDate35);
        org.springframework.samples.petclinic.owner.Visit visit37 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str38 = visit37.getDescription();
        visit37.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit41 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str42 = visit41.getDescription();
        visit41.setId((java.lang.Integer) 10);
        java.lang.String str45 = visit41.getDescription();
        java.time.LocalDate localDate46 = visit41.getDate();
        visit37.setDate(localDate46);
        visit29.setDate(localDate46);
        java.time.LocalDate localDate49 = visit29.getDate();
        visit24.setDate(localDate49);
        org.springframework.validation.BindingResult bindingResult51 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes52 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str53 = visitController1.processNewVisitForm(owner6, (int) (byte) 10, visit24, bindingResult51, redirectAttributes52);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(pet22);
        org.junit.Assert.assertNull(int30);
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertNotNull(localDate35);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNull(str42);
        org.junit.Assert.assertNull(str45);
        org.junit.Assert.assertNotNull(localDate46);
        org.junit.Assert.assertNotNull(localDate49);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test549");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test550");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        owner0.setLastName("");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test551");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test552");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test553");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        java.lang.String str8 = owner0.getFirstName();
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test554");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.lang.String str8 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate9 = visitController1.minVisitDate();
        java.lang.String str10 = visitController1.initNewVisitForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test555");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        java.lang.String str8 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        // The following exception was thrown during execution in test generation
        try {
            pet11.setId((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test556");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int11 = visit10.getId();
        visit10.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate14 = visit10.getDate();
        visit8.setDate(localDate14);
        org.springframework.samples.petclinic.owner.Visit visit16 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str17 = visit16.getDescription();
        visit16.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str21 = visit20.getDescription();
        visit20.setId((java.lang.Integer) 10);
        java.lang.String str24 = visit20.getDescription();
        java.time.LocalDate localDate25 = visit20.getDate();
        visit16.setDate(localDate25);
        visit8.setDate(localDate25);
        java.time.LocalDate localDate28 = visit8.getDate();
        visit0.setDate(localDate28);
        org.springframework.samples.petclinic.owner.Visit visit30 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str31 = visit30.getDescription();
        visit30.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit34 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str35 = visit34.getDescription();
        visit34.setId((java.lang.Integer) 10);
        java.lang.String str38 = visit34.getDescription();
        java.time.LocalDate localDate39 = visit34.getDate();
        visit30.setDate(localDate39);
        java.time.LocalDate localDate41 = visit30.getDate();
        visit0.setDate(localDate41);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository43 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController44 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository43);
        java.lang.String str45 = visitController44.initNewVisitForm();
        java.time.LocalDate localDate46 = visitController44.minVisitDate();
        java.lang.String str47 = visitController44.initNewVisitForm();
        java.lang.String str48 = visitController44.initNewVisitForm();
        java.time.LocalDate localDate49 = visitController44.minVisitDate();
        visit0.setDate(localDate49);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNotNull(localDate14);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNotNull(localDate28);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(localDate39);
        org.junit.Assert.assertNotNull(localDate41);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str45, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str47, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str48, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate49);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test557");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.lang.String str8 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setLastName("");
        owner9.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet16 = owner9.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet18 = owner9.getPet("hi!");
        java.lang.String str19 = owner9.getCity();
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int22 = visit21.getId();
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int24 = visit23.getId();
        visit23.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate27 = visit23.getDate();
        visit21.setDate(localDate27);
        java.lang.Integer int29 = visit21.getId();
        org.springframework.validation.BindingResult bindingResult30 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes31 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str32 = visitController1.processNewVisitForm(owner9, (int) '#', visit21, bindingResult30, redirectAttributes31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(pet18);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNotNull(localDate27);
        org.junit.Assert.assertNull(int29);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test558");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        owner0.setCity("");
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test559");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.lang.Integer int6 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        visit7.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate11 = visit7.getDate();
        java.time.LocalDate localDate12 = visit7.getDate();
        visit0.setDate(localDate12);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNotNull(localDate12);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test560");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet((java.lang.Integer) 0);
        boolean boolean16 = owner0.isNew();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test561");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test562");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit12 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str13 = visit12.getDescription();
        visit12.setId((java.lang.Integer) 10);
        java.lang.String str16 = visit12.getDescription();
        java.time.LocalDate localDate17 = visit12.getDate();
        visit8.setDate(localDate17);
        visit0.setDate(localDate17);
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int21 = visit20.getId();
        visit20.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate24 = visit20.getDate();
        visit0.setDate(localDate24);
        java.time.LocalDate localDate26 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertNotNull(localDate24);
        org.junit.Assert.assertNotNull(localDate26);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test563");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        java.lang.String str10 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test564");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getLastName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test565");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setFirstName("hi!");
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test566");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test567");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.lang.String str8 = visitController1.initNewVisitForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test568");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test569");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getCity();
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test570");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getCity();
        java.lang.String str8 = owner0.getFirstName();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test571");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = visit0.getDate();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.time.LocalDate localDate6 = visit0.getDate();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        visit7.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate11 = visit7.getDate();
        java.time.LocalDate localDate12 = visit7.getDate();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository13 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController14 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository13);
        java.lang.String str15 = visitController14.initNewVisitForm();
        java.time.LocalDate localDate16 = visitController14.minVisitDate();
        visit7.setDate(localDate16);
        visit0.setDate(localDate16);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str15, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate16);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test572");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 1);
        java.lang.Integer int4 = visit0.getId();
        java.time.LocalDate localDate5 = visit0.getDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test573");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit(10, 0, strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test574");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test575");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test576");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.lang.String str4 = visit0.getDescription();
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        java.lang.String str9 = visit7.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setDescription("hi!");
        visit10.setDescription("hi!");
        java.time.LocalDate localDate16 = visit10.getDate();
        visit7.setDate(localDate16);
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int19 = visit18.getId();
        visit18.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate22 = visit18.getDate();
        java.time.LocalDate localDate23 = visit18.getDate();
        visit7.setDate(localDate23);
        visit0.setDate(localDate23);
        java.lang.String str26 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 100);
        visit0.setDescription("");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(localDate16);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "hi!" + "'", str26, "hi!");
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test577");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        owner0.setFirstName("");
        java.lang.Class<?> wildcardClass16 = owner0.getClass();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test578");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        java.time.LocalDate localDate4 = visit0.getDate();
        org.springframework.samples.petclinic.owner.Visit visit5 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int6 = visit5.getId();
        visit5.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate9 = visit5.getDate();
        java.time.LocalDate localDate10 = visit5.getDate();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository11 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController12 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository11);
        java.lang.String str13 = visitController12.initNewVisitForm();
        java.time.LocalDate localDate14 = visitController12.minVisitDate();
        visit5.setDate(localDate14);
        visit0.setDate(localDate14);
        java.lang.String str17 = visit0.getDescription();
        visit0.setDescription("pets/createOrUpdateVisitForm");
        boolean boolean20 = visit0.isNew();
        java.lang.String str21 = visit0.getDescription();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertNotNull(localDate10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate14);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str21, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test579");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getFirstName();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test580");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 10);
        owner0.setId((java.lang.Integer) 100);
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test581");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 10);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList14 = owner0.getPets();
        java.lang.String str15 = owner0.getCity();
        java.lang.String str16 = owner0.getCity();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test582");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str8 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test583");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate8 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate8);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test584");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getFirstName();
        java.lang.String str8 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test585");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit(0, 0, strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test586");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList7);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test587");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setAddress("");
        owner0.setCity("");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test588");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit12 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str13 = visit12.getDescription();
        visit12.setId((java.lang.Integer) 10);
        java.lang.String str16 = visit12.getDescription();
        java.time.LocalDate localDate17 = visit12.getDate();
        visit8.setDate(localDate17);
        visit0.setDate(localDate17);
        java.lang.String str20 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test589");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) (short) 10, (-1), strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test590");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str12 = owner0.toString();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test591");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        java.lang.String str6 = owner0.getAddress();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test592");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getTelephone();
        java.lang.String str10 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(petList11);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test593");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test594");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str12 = owner0.getFirstName();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test595");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = null;
        visit0.setDate(localDate4);
        visit0.setId((java.lang.Integer) 10);
        visit0.setDescription("hi!");
        java.lang.String str10 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test596");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test597");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("");
        java.lang.String str10 = owner0.toString();
        owner0.setCity("hi!");
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test598");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository8 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController9 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository8);
        java.lang.String str10 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate11 = visitController9.minVisitDate();
        java.lang.String str12 = visitController9.initNewVisitForm();
        java.lang.String str13 = visitController9.initNewVisitForm();
        java.lang.String str14 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate15 = visitController9.minVisitDate();
        visit0.setDate(localDate15);
        java.time.LocalDate localDate17 = visit0.getDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str12, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str14, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNotNull(localDate17);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test599");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository8 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController9 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository8);
        java.lang.String str10 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate11 = visitController9.minVisitDate();
        java.lang.String str12 = visitController9.initNewVisitForm();
        java.lang.String str13 = visitController9.initNewVisitForm();
        java.lang.String str14 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate15 = visitController9.minVisitDate();
        visit0.setDate(localDate15);
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int18 = visit17.getId();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        visit19.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate23 = visit19.getDate();
        visit17.setDate(localDate23);
        org.springframework.samples.petclinic.owner.Visit visit25 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int26 = visit25.getId();
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int28 = visit27.getId();
        visit27.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate31 = visit27.getDate();
        visit25.setDate(localDate31);
        org.springframework.samples.petclinic.owner.Visit visit33 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str34 = visit33.getDescription();
        visit33.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit37 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str38 = visit37.getDescription();
        visit37.setId((java.lang.Integer) 10);
        java.lang.String str41 = visit37.getDescription();
        java.time.LocalDate localDate42 = visit37.getDate();
        visit33.setDate(localDate42);
        visit25.setDate(localDate42);
        java.time.LocalDate localDate45 = visit25.getDate();
        visit17.setDate(localDate45);
        visit0.setDate(localDate45);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str12, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str14, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertNotNull(localDate31);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNotNull(localDate42);
        org.junit.Assert.assertNotNull(localDate45);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test600");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Integer int6 = pet5.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test601");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("");
        owner6.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner6.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner6.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str18 = visit17.getDescription();
        visit17.setId((java.lang.Integer) 10);
        java.lang.String str21 = visit17.getDescription();
        java.time.LocalDate localDate22 = visit17.getDate();
        java.time.LocalDate localDate23 = visit17.getDate();
        java.lang.String str24 = visit17.getDescription();
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = visitController1.processNewVisitForm(owner6, (int) (byte) 10, visit17, bindingResult25, redirectAttributes26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNull(str24);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test602");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("hi!", false);
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet17 = null;
        owner0.addPet(pet17);
        java.lang.Integer int19 = owner0.getId();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(int19);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test603");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        owner0.setAddress("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        org.junit.Assert.assertNotNull(petList7);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test604");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository8 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController9 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository8);
        java.lang.String str10 = visitController9.initNewVisitForm();
        java.lang.String str11 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate12 = visitController9.minVisitDate();
        visit0.setDate(localDate12);
        boolean boolean14 = visit0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str11, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test605");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test606");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 10);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test607");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        owner0.setFirstName("");
        boolean boolean13 = owner0.isNew();
        java.lang.String str14 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test608");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str12 = owner0.getAddress();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test609");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("");
        owner6.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner6.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner6.getPet("", false);
        owner6.setLastName("");
        owner6.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet20 = null;
        owner6.addPet(pet20);
        owner6.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Visit visit25 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int26 = visit25.getId();
        java.lang.String str27 = visit25.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit28 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str29 = visit28.getDescription();
        visit28.setDescription("hi!");
        visit28.setDescription("hi!");
        java.time.LocalDate localDate34 = visit28.getDate();
        visit25.setDate(localDate34);
        org.springframework.samples.petclinic.owner.Visit visit36 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int37 = visit36.getId();
        visit36.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate40 = visit36.getDate();
        java.time.LocalDate localDate41 = visit36.getDate();
        visit25.setDate(localDate41);
        org.springframework.samples.petclinic.owner.Visit visit43 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int44 = visit43.getId();
        org.springframework.samples.petclinic.owner.Visit visit45 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int46 = visit45.getId();
        visit45.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate49 = visit45.getDate();
        visit43.setDate(localDate49);
        java.lang.String str51 = visit43.getDescription();
        java.lang.Integer int52 = visit43.getId();
        java.time.LocalDate localDate53 = visit43.getDate();
        visit25.setDate(localDate53);
        java.lang.String str55 = visit25.getDescription();
        org.springframework.validation.BindingResult bindingResult56 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes57 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str58 = visitController1.processNewVisitForm(owner6, 1, visit25, bindingResult56, redirectAttributes57);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(int26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNotNull(localDate34);
        org.junit.Assert.assertNull(int37);
        org.junit.Assert.assertNotNull(localDate40);
        org.junit.Assert.assertNotNull(localDate41);
        org.junit.Assert.assertNull(int44);
        org.junit.Assert.assertNull(int46);
        org.junit.Assert.assertNotNull(localDate49);
        org.junit.Assert.assertNull(str51);
        org.junit.Assert.assertNull(int52);
        org.junit.Assert.assertNotNull(localDate53);
        org.junit.Assert.assertNull(str55);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test610");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.toString();
        owner0.setLastName("hi!");
        owner0.setCity("");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test611");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder8 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test612");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test613");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        owner8.setCity("hi!");
        java.lang.String str13 = owner8.getCity();
        java.lang.String str14 = owner8.getAddress();
        java.lang.String str15 = owner8.toString();
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int18 = visit17.getId();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        visit19.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate23 = visit19.getDate();
        visit17.setDate(localDate23);
        java.lang.String str25 = visit17.getDescription();
        java.lang.String str26 = visit17.getDescription();
        java.lang.String str27 = visit17.getDescription();
        org.springframework.validation.BindingResult bindingResult28 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes29 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = visitController1.processNewVisitForm(owner8, (int) (short) 1, visit17, bindingResult28, redirectAttributes29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNull(str27);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test614");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder7 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test615");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.Integer int6 = owner0.getId();
        owner0.setId((java.lang.Integer) 0);
        owner0.setCity("");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(int6);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test616");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(petList10);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest1.test617");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        owner0.setFirstName("hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
    }
}

