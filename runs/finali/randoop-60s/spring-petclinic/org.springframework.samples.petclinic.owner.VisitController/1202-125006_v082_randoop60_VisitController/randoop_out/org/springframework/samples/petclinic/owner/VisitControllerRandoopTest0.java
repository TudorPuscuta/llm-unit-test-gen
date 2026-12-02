package org.springframework.samples.petclinic.owner;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class VisitControllerRandoopTest0 {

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
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test001");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test002");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Visit visit4 = new org.springframework.samples.petclinic.owner.Visit();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test003");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getCity();
        java.lang.Class<?> wildcardClass4 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test004");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str7 = visit6.getDescription();
        visit6.setId((java.lang.Integer) 10);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test005");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int12);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test006");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        org.springframework.web.bind.WebDataBinder webDataBinder2 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test007");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str7 = visit6.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test008");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit6 = visitController1.loadPetWithVisit(1, 0, strMap5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test009");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.util.Map<java.lang.String, java.lang.Object> strMap4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit5 = visitController1.loadPetWithVisit((int) (short) 0, (int) (short) 10, strMap4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test010");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        visit11.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate15 = visit11.getDate();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNotNull(localDate15);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test011");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit4 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int5 = visit4.getId();
        visit4.setId((java.lang.Integer) 0);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test012");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder3 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test013");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.util.Map<java.lang.String, java.lang.Object> strMap4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit5 = visitController1.loadPetWithVisit((int) (byte) 10, (int) '4', strMap4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test014");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit6 = visitController1.loadPetWithVisit((int) '#', 0, strMap5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test015");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str8 = visit7.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test016");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        owner0.setTelephone("hi!");
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test017");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        java.lang.Class<?> wildcardClass8 = visit0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test018");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.util.Map<java.lang.String, java.lang.Object> strMap4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit5 = visitController1.loadPetWithVisit((int) (short) 100, (-1), strMap4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test019");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit4 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str5 = visit4.getDescription();
        visit4.setDescription("hi!");
        visit4.setDescription("hi!");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test020");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test021");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setLastName("");
        owner4.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner4.addPet(pet9);
        org.springframework.samples.petclinic.owner.Pet pet13 = owner4.getPet("", false);
        java.lang.String str14 = owner4.getLastName();
        java.lang.String str15 = owner4.getCity();
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate18 = null;
        visit17.setDate(localDate18);
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = visitController1.processNewVisitForm(owner4, 100, visit17, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test022");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit((int) (short) 1, (int) (short) 10, strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test023");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        boolean boolean6 = visit0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test024");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = pet7.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test025");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner3 = new org.springframework.samples.petclinic.owner.Owner();
        owner3.setLastName("");
        owner3.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner3.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit12 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int13 = visit12.getId();
        visit12.setId((java.lang.Integer) 0);
        org.springframework.validation.BindingResult bindingResult16 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes17 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = visitController1.processNewVisitForm(owner3, (int) (byte) -1, visit12, bindingResult16, redirectAttributes17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(int13);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test026");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit(0, (int) (short) -1, strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test027");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        org.springframework.samples.petclinic.owner.Owner owner2 = new org.springframework.samples.petclinic.owner.Owner();
        owner2.setLastName("");
        owner2.setCity("hi!");
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setId((java.lang.Integer) 10);
        java.lang.String str12 = visit8.getDescription();
        java.time.LocalDate localDate13 = visit8.getDate();
        org.springframework.validation.BindingResult bindingResult14 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = visitController1.processNewVisitForm(owner2, 10, visit8, bindingResult14, redirectAttributes15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(localDate13);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test028");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit9 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str10 = visit9.getDescription();
        visit9.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setId((java.lang.Integer) 10);
        java.lang.String str17 = visit13.getDescription();
        java.time.LocalDate localDate18 = visit13.getDate();
        visit9.setDate(localDate18);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(localDate18);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test029");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate9 = null;
        visit8.setDate(localDate9);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test030");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Visit visit12 = new org.springframework.samples.petclinic.owner.Visit();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test031");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setId((java.lang.Integer) 10);
        java.lang.String str12 = visit8.getDescription();
        java.time.LocalDate localDate13 = visit8.getDate();
        visit8.setDescription("hi!");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(localDate13);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test032");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getCity();
        owner0.setId((java.lang.Integer) 100);
        java.lang.Class<?> wildcardClass14 = owner0.getClass();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test033");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 0);
        java.lang.Class<?> wildcardClass12 = owner0.getClass();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test034");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit(1, (int) (byte) 100, strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test035");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 0);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = pet11.isNew();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test036");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int7 = visit6.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        visit8.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate12 = visit8.getDate();
        visit6.setDate(localDate12);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        visit18.setId((java.lang.Integer) 10);
        java.lang.String str22 = visit18.getDescription();
        java.time.LocalDate localDate23 = visit18.getDate();
        visit14.setDate(localDate23);
        visit6.setDate(localDate23);
        visit0.setDate(localDate23);
        java.lang.Class<?> wildcardClass27 = visit0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNotNull(wildcardClass27);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test037");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.Class<?> wildcardClass4 = localDate3.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test038");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Visit visit9 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int10 = visit9.getId();
        visit9.setId((java.lang.Integer) 0);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test039");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test040");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate8 = null;
        visit7.setDate(localDate8);
        java.time.LocalDate localDate10 = null;
        visit7.setDate(localDate10);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test041");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setLastName("");
        owner4.setId((java.lang.Integer) 10);
        owner4.setCity("");
        boolean boolean11 = owner4.isNew();
        boolean boolean12 = owner4.isNew();
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int15 = visit14.getId();
        visit14.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate18 = visit14.getDate();
        java.time.LocalDate localDate19 = visit14.getDate();
        org.springframework.validation.BindingResult bindingResult20 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes21 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = visitController1.processNewVisitForm(owner4, 1, visit14, bindingResult20, redirectAttributes21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNotNull(localDate18);
        org.junit.Assert.assertNotNull(localDate19);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test042");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.lang.Class<?> wildcardClass5 = visit0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test043");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.toString();
        owner0.setAddress("");
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test044");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test045");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit(0, (int) (short) 100, strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test046");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        owner0.setTelephone("hi!");
        owner0.setTelephone("hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test047");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setDescription("hi!");
        visit8.setDescription("");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test048");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test049");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.Class<?> wildcardClass3 = owner0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test050");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("");
        owner7.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner7.addPet(pet12);
        org.springframework.samples.petclinic.owner.Pet pet16 = owner7.getPet("", false);
        java.lang.String str17 = owner7.getLastName();
        java.lang.String str18 = owner7.getCity();
        owner7.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Visit visit22 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str23 = visit22.getDescription();
        visit22.setDescription("hi!");
        visit22.setDescription("");
        visit22.setDescription("");
        org.springframework.validation.BindingResult bindingResult30 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes31 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str32 = visitController1.processNewVisitForm(owner7, 10, visit22, bindingResult30, redirectAttributes31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test051");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (short) 10, (int) 'a', strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test052");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit6 = visitController1.loadPetWithVisit((int) (short) -1, (int) '#', strMap5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test053");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        owner0.setCity("hi!");
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test054");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test055");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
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
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test056");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.Class<?> wildcardClass6 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test057");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        owner0.setLastName("");
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test058");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test059");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        java.lang.String str2 = owner0.toString();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList3 = owner0.getPets();
        org.junit.Assert.assertNotNull(petList3);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test060");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate8 = null;
        visit7.setDate(localDate8);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test061");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test062");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str8 = visit7.getDescription();
        visit7.setId((java.lang.Integer) 10);
        java.lang.String str11 = visit7.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test063");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet17);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test064");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit((int) (short) 0, (int) (short) 1, strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test065");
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
        java.time.LocalDate localDate13 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(localDate13);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test066");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setAddress("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("");
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test067");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test068");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setLastName("");
        owner4.setCity("hi!");
        java.lang.String str9 = owner4.getCity();
        java.lang.String str10 = owner4.getAddress();
        java.lang.String str11 = owner4.getTelephone();
        java.lang.String str12 = owner4.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet15 = owner4.getPet("pets/createOrUpdateVisitForm", false);
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str18 = visit17.getDescription();
        visit17.setId((java.lang.Integer) 10);
        java.lang.String str21 = visit17.getDescription();
        java.time.LocalDate localDate22 = visit17.getDate();
        visit17.setDescription("hi!");
        org.springframework.validation.BindingResult bindingResult25 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = visitController1.processNewVisitForm(owner4, (int) 'a', visit17, bindingResult25, redirectAttributes26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(localDate22);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test069");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.String str5 = owner0.getFirstName();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test070");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit((int) 'a', (int) '#', strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test071");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("pets/createOrUpdateVisitForm");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(int7);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test072");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test073");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test074");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("");
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test075");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Visit visit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Visit must not be null!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test076");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test077");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit(100, (int) (byte) 10, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test078");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit6 = visitController1.loadPetWithVisit((int) (byte) 0, (int) (short) 1, strMap5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test079");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int7 = visit6.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        visit8.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate12 = visit8.getDate();
        visit6.setDate(localDate12);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        visit18.setId((java.lang.Integer) 10);
        java.lang.String str22 = visit18.getDescription();
        java.time.LocalDate localDate23 = visit18.getDate();
        visit14.setDate(localDate23);
        visit6.setDate(localDate23);
        visit0.setDate(localDate23);
        boolean boolean27 = visit0.isNew();
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test080");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test081");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        owner0.setTelephone("hi!");
        owner0.setLastName("hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test082");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.String str5 = owner0.getTelephone();
        java.lang.String str6 = owner0.getAddress();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test083");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit11 = visitController1.loadPetWithVisit((int) (byte) 1, 0, strMap10);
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
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test084");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit(1, (int) ' ', strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test085");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setDescription("hi!");
        visit10.setDescription("hi!");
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
        visit10.setDate(localDate33);
        boolean boolean37 = visit10.isNew();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNotNull(localDate33);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test086");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test087");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.util.Map<java.lang.String, java.lang.Object> strMap4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit5 = visitController1.loadPetWithVisit((int) '#', (int) '#', strMap4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test088");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        java.lang.String str8 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setId((java.lang.Integer) 10);
        java.lang.String str14 = visit10.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test089");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test090");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test091");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getCity();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test092");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.lang.String str4 = visit0.getDescription();
        visit0.setDescription("");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test093");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        boolean boolean5 = owner0.isNew();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test094");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test095");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test096");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test097");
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
        java.lang.Integer int11 = visit0.getId();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test098");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        java.lang.Class<?> wildcardClass3 = owner0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test099");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test100");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test101");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setCity("hi!");
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test102");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test103");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int11 = visit10.getId();
        visit10.setId((java.lang.Integer) 0);
        java.lang.String str14 = visit10.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(int11);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test104");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        owner0.setCity("hi!");
        java.lang.String str8 = owner0.getAddress();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test105");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("");
        java.lang.String str12 = owner0.getCity();
        owner0.setAddress("");
        java.lang.String str15 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test106");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test107");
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
        java.lang.String str14 = visit0.getDescription();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str11, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test108");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int15 = visit14.getId();
        visit14.setId((java.lang.Integer) 0);
        java.lang.String str18 = visit14.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test109");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test110");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setAddress("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", true);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test111");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        owner4.setLastName("");
        owner4.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner4.addPet(pet9);
        java.lang.String str11 = owner4.getAddress();
        java.lang.String str12 = owner4.getCity();
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setDescription("hi!");
        visit14.setDescription("");
        java.lang.String str20 = visit14.getDescription();
        org.springframework.validation.BindingResult bindingResult21 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes22 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = visitController1.processNewVisitForm(owner4, (int) (short) 1, visit14, bindingResult21, redirectAttributes22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test112");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test113");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (short) 1, 0, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test114");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str8 = owner0.getCity();
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test115");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getCity();
        java.lang.String str8 = owner0.toString();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test116");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        owner0.setId((java.lang.Integer) (-1));
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test117");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setCity("pets/createOrUpdateVisitForm");
        owner0.setAddress("hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test118");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit9 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int10 = visit9.getId();
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        visit11.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate15 = visit11.getDate();
        visit9.setDate(localDate15);
        java.lang.Integer int17 = visit9.getId();
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int19 = visit18.getId();
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int21 = visit20.getId();
        visit20.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate24 = visit20.getDate();
        visit18.setDate(localDate24);
        org.springframework.samples.petclinic.owner.Visit visit26 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str27 = visit26.getDescription();
        visit26.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit30 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str31 = visit30.getDescription();
        visit30.setId((java.lang.Integer) 10);
        java.lang.String str34 = visit30.getDescription();
        java.time.LocalDate localDate35 = visit30.getDate();
        visit26.setDate(localDate35);
        visit18.setDate(localDate35);
        visit9.setDate(localDate35);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int10);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertNotNull(localDate24);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(localDate35);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test119");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test120");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test121");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.lang.Integer int13 = owner0.getId();
        java.lang.String str14 = owner0.getTelephone();
        java.lang.String str15 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test122");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test123");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.util.Map<java.lang.String, java.lang.Object> strMap4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit5 = visitController1.loadPetWithVisit((int) (short) 1, (int) (byte) 1, strMap4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test124");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getLastName();
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNull(int10);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test125");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) 'a', (int) (byte) 10, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test126");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        owner0.setLastName("");
        java.lang.String str8 = owner0.getFirstName();
        java.lang.Class<?> wildcardClass9 = owner0.getClass();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test127");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test128");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.lang.Integer int5 = owner0.getId();
        owner0.setCity("hi!");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test129");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet4 = owner0.getPet((java.lang.Integer) 10);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.junit.Assert.assertNull(pet4);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test130");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        boolean boolean8 = owner0.isNew();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test131");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test132");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test133");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner4 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean5 = owner4.isNew();
        java.lang.Integer int6 = owner4.getId();
        owner4.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner4.getPets();
        owner4.setCity("hi!");
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setDescription("hi!");
        visit13.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int22 = visit21.getId();
        visit21.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate25 = visit21.getDate();
        visit19.setDate(localDate25);
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str28 = visit27.getDescription();
        visit27.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit31 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str32 = visit31.getDescription();
        visit31.setId((java.lang.Integer) 10);
        java.lang.String str35 = visit31.getDescription();
        java.time.LocalDate localDate36 = visit31.getDate();
        visit27.setDate(localDate36);
        visit19.setDate(localDate36);
        visit13.setDate(localDate36);
        org.springframework.validation.BindingResult bindingResult40 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes41 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str42 = visitController1.processNewVisitForm(owner4, (int) (byte) 0, visit13, bindingResult40, redirectAttributes41);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList9);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNotNull(localDate36);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test134");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit(100, 0, strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test135");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test136");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test137");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getFirstName();
        java.lang.Class<?> wildcardClass8 = owner0.getClass();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test138");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        owner0.setTelephone("hi!");
        java.lang.Class<?> wildcardClass12 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test139");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.lang.Class<?> wildcardClass8 = localDate7.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test140");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        java.lang.String str14 = owner0.getTelephone();
        java.lang.String str15 = owner0.getAddress();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test141");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        visit11.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate15 = null;
        visit11.setDate(localDate15);
        java.lang.String str17 = visit11.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test142");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) ' ', (int) '4', strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test143");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int8 = visit7.getId();
        java.lang.String str9 = visit7.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setDescription("hi!");
        visit10.setDescription("hi!");
        java.time.LocalDate localDate16 = visit10.getDate();
        visit7.setDate(localDate16);
        java.lang.Integer int18 = visit7.getId();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(localDate16);
        org.junit.Assert.assertNull(int18);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test144");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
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
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test145");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test146");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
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
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test147");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("", true);
        org.springframework.samples.petclinic.owner.Visit visit15 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate16 = null;
        visit15.setDate(localDate16);
        org.springframework.validation.BindingResult bindingResult18 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes19 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = visitController1.processNewVisitForm(owner8, (int) (short) 100, visit15, bindingResult18, redirectAttributes19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test148");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (byte) 10, 1, strMap8);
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
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test149");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str6 = owner0.getLastName();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test150");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int7 = visit6.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        visit8.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate12 = visit8.getDate();
        visit6.setDate(localDate12);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        visit18.setId((java.lang.Integer) 10);
        java.lang.String str22 = visit18.getDescription();
        java.time.LocalDate localDate23 = visit18.getDate();
        visit14.setDate(localDate23);
        visit6.setDate(localDate23);
        visit0.setDate(localDate23);
        boolean boolean27 = visit0.isNew();
        java.lang.String str28 = visit0.getDescription();
        java.lang.Integer int29 = visit0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "hi!" + "'", str28, "hi!");
        org.junit.Assert.assertNull(int29);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test151");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("");
        owner7.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner7.addPet(pet12);
        java.lang.String str14 = owner7.getAddress();
        owner7.setCity("");
        owner7.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int21 = visit20.getId();
        visit20.setId((java.lang.Integer) 0);
        visit20.setDescription("hi!");
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = visitController1.processNewVisitForm(owner7, 0, visit20, bindingResult26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int21);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test152");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test153");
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
            org.springframework.samples.petclinic.owner.Visit visit12 = visitController1.loadPetWithVisit((int) (byte) 1, (int) (short) 0, strMap11);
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
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test154");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("");
        java.lang.String str12 = owner0.getCity();
        java.lang.String str13 = owner0.toString();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test155");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test156");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        org.springframework.web.bind.WebDataBinder webDataBinder5 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test157");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str6 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test158");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getTelephone();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test159");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test160");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner6.addPet(pet7);
        owner6.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner6.getPets();
        java.lang.String str12 = owner6.getAddress();
        owner6.setId((java.lang.Integer) 0);
        java.lang.String str15 = owner6.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int18 = visit17.getId();
        visit17.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate21 = visit17.getDate();
        org.springframework.samples.petclinic.owner.Visit visit22 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str23 = visit22.getDescription();
        visit22.setDescription("hi!");
        visit22.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit28 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int29 = visit28.getId();
        org.springframework.samples.petclinic.owner.Visit visit30 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int31 = visit30.getId();
        visit30.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate34 = visit30.getDate();
        visit28.setDate(localDate34);
        org.springframework.samples.petclinic.owner.Visit visit36 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str37 = visit36.getDescription();
        visit36.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit40 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str41 = visit40.getDescription();
        visit40.setId((java.lang.Integer) 10);
        java.lang.String str44 = visit40.getDescription();
        java.time.LocalDate localDate45 = visit40.getDate();
        visit36.setDate(localDate45);
        visit28.setDate(localDate45);
        visit22.setDate(localDate45);
        visit17.setDate(localDate45);
        org.springframework.validation.BindingResult bindingResult50 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes51 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str52 = visitController1.processNewVisitForm(owner6, 0, visit17, bindingResult50, redirectAttributes51);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertNotNull(localDate21);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNull(int29);
        org.junit.Assert.assertNull(int31);
        org.junit.Assert.assertNotNull(localDate34);
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertNull(str41);
        org.junit.Assert.assertNull(str44);
        org.junit.Assert.assertNotNull(localDate45);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test161");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        owner0.setCity("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit15 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int16 = visit15.getId();
        visit15.setId((java.lang.Integer) 0);
        java.lang.String str19 = visit15.getDescription();
        visit15.setDescription("hi!");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test162");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        java.lang.String str2 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit3 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str4 = visit3.getDescription();
        visit3.setDescription("hi!");
        visit3.setDescription("hi!");
        java.time.LocalDate localDate9 = visit3.getDate();
        visit0.setDate(localDate9);
        java.lang.Integer int11 = visit0.getId();
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertNull(int11);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test163");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) '4', (int) (byte) 100, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test164");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = null;
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        visit8.setDescription("pets/createOrUpdateVisitForm");
        org.springframework.validation.BindingResult bindingResult12 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = visitController1.processNewVisitForm(owner6, (int) '4', visit8, bindingResult12, redirectAttributes13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int9);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test165");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", true);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test166");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test167");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str9 = visit8.getDescription();
        visit8.setDescription("hi!");
        visit8.setDescription("");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test168");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) (byte) 100, (int) (byte) 0, strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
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
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test169");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test170");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("");
        java.lang.String str12 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test171");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test172");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test173");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("");
        java.lang.String str12 = owner0.getAddress();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test174");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        owner0.setCity("");
        java.lang.Class<?> wildcardClass11 = owner0.getClass();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test175");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = null;
        visit0.setDate(localDate4);
        java.lang.String str6 = visit0.getDescription();
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test176");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        java.lang.String str5 = owner0.toString();
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test177");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.String str2 = owner0.getTelephone();
        java.lang.Integer int3 = owner0.getId();
        java.lang.String str4 = owner0.getCity();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test178");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getCity();
        java.lang.String str11 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setDescription("hi!");
        visit13.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int22 = visit21.getId();
        visit21.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate25 = visit21.getDate();
        visit19.setDate(localDate25);
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str28 = visit27.getDescription();
        visit27.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit31 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str32 = visit31.getDescription();
        visit31.setId((java.lang.Integer) 10);
        java.lang.String str35 = visit31.getDescription();
        java.time.LocalDate localDate36 = visit31.getDate();
        visit27.setDate(localDate36);
        visit19.setDate(localDate36);
        visit13.setDate(localDate36);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNotNull(localDate36);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test179");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str12 = visit11.getDescription();
        visit11.setDescription("hi!");
        visit11.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int18 = visit17.getId();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        visit19.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate23 = visit19.getDate();
        visit17.setDate(localDate23);
        org.springframework.samples.petclinic.owner.Visit visit25 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str26 = visit25.getDescription();
        visit25.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit29 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str30 = visit29.getDescription();
        visit29.setId((java.lang.Integer) 10);
        java.lang.String str33 = visit29.getDescription();
        java.time.LocalDate localDate34 = visit29.getDate();
        visit25.setDate(localDate34);
        visit17.setDate(localDate34);
        visit11.setDate(localDate34);
        java.lang.String str38 = visit11.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(int18);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNotNull(localDate34);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "hi!" + "'", str38, "hi!");
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test180");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getTelephone();
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test181");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        owner0.setLastName("");
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test182");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test183");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getLastName();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test184");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getFirstName();
        owner0.setAddress("hi!");
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test185");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        owner0.setLastName("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setTelephone("");
        boolean boolean10 = owner0.isNew();
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test186");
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
        java.lang.Class<?> wildcardClass11 = visit0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test187");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder4 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test188");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate8 = null;
        visit7.setDate(localDate8);
        java.time.LocalDate localDate10 = null;
        visit7.setDate(localDate10);
        java.lang.String str12 = visit7.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test189");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        owner0.setTelephone("hi!");
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test190");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test191");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        owner0.setCity("pets/createOrUpdateVisitForm");
        boolean boolean9 = owner0.isNew();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test192");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test193");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("hi!");
        java.lang.Class<?> wildcardClass8 = visit0.getClass();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test194");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.time.LocalDate localDate6 = visit0.getDate();
        java.lang.String str7 = visit0.getDescription();
        java.time.LocalDate localDate8 = visit0.getDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(localDate8);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test195");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 100);
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test196");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        owner0.setTelephone("");
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test197");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.getAddress();
        owner0.setLastName("hi!");
        java.lang.String str9 = owner0.getLastName();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test198");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 100);
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        owner0.setLastName("");
        java.lang.String str14 = owner0.getLastName();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test199");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getCity();
        java.lang.String str5 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test200");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        visit13.setId((java.lang.Integer) 10);
        java.lang.String str17 = visit13.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int19 = visit18.getId();
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int21 = visit20.getId();
        visit20.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate24 = visit20.getDate();
        visit18.setDate(localDate24);
        org.springframework.samples.petclinic.owner.Visit visit26 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str27 = visit26.getDescription();
        visit26.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit30 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str31 = visit30.getDescription();
        visit30.setId((java.lang.Integer) 10);
        java.lang.String str34 = visit30.getDescription();
        java.time.LocalDate localDate35 = visit30.getDate();
        visit26.setDate(localDate35);
        visit18.setDate(localDate35);
        visit13.setDate(localDate35);
        org.springframework.samples.petclinic.owner.Visit visit39 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int40 = visit39.getId();
        visit39.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate43 = visit39.getDate();
        visit13.setDate(localDate43);
        boolean boolean45 = visit13.isNew();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 100, visit13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(int19);
        org.junit.Assert.assertNull(int21);
        org.junit.Assert.assertNotNull(localDate24);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(localDate35);
        org.junit.Assert.assertNull(int40);
        org.junit.Assert.assertNotNull(localDate43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test201");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str6 = owner0.getLastName();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test202");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.getCity();
        java.lang.String str5 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test203");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (byte) -1, (int) (byte) 10, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test204");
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
            org.springframework.samples.petclinic.owner.Visit visit12 = visitController1.loadPetWithVisit(1, (int) (byte) 1, strMap11);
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
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test205");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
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
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test206");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit11 = visitController1.loadPetWithVisit((-1), (int) (short) 100, strMap10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test207");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.web.bind.WebDataBinder webDataBinder6 = null;
        // The following exception was thrown during execution in test generation
        try {
            visitController1.setAllowedFields(webDataBinder6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.web.bind.WebDataBinder.setDisallowedFields(String[])\" because \"dataBinder\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test208");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        owner0.setCity("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test209");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        java.lang.Class<?> wildcardClass4 = owner0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test210");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("");
        owner7.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str14 = visit13.getDescription();
        org.springframework.validation.BindingResult bindingResult15 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes16 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = visitController1.processNewVisitForm(owner7, (int) (short) 100, visit13, bindingResult15, redirectAttributes16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test211");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test212");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.String str5 = owner0.getTelephone();
        java.lang.String str6 = owner0.getTelephone();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test213");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        java.lang.String str9 = owner0.getCity();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test214");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test215");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit(100, (int) (short) 100, strMap8);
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
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test216");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        java.lang.String str13 = owner0.getFirstName();
        owner0.setCity("");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test217");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test218");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getCity();
        boolean boolean11 = owner0.isNew();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test219");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setFirstName("hi!");
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test220");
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
        java.time.LocalDate localDate20 = visit0.getDate();
        visit0.setDescription("hi!");
        visit0.setId((java.lang.Integer) 10);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNotNull(localDate20);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test221");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = visit0.getDate();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test222");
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
        owner0.setAddress("hi!");
        java.lang.String str16 = owner0.getCity();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test223");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit((int) (short) -1, (int) (short) -1, strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test224");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setCity("hi!");
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test225");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", false);
        java.lang.String str13 = owner0.getCity();
        java.lang.String str14 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet17 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str20 = visit19.getDescription();
        visit19.setDescription("hi!");
        visit19.setDescription("");
        java.lang.String str25 = visit19.getDescription();
        java.lang.String str26 = visit19.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNull(pet17);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test226");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        java.lang.Integer int8 = visit0.getId();
        java.lang.String str9 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test227");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getAddress();
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test228");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getTelephone();
        java.lang.String str7 = owner0.getTelephone();
        java.lang.String str8 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test229");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.String str8 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test230");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit7 = visitController1.loadPetWithVisit((int) (short) 100, (int) '4', strMap6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test231");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner8.addPet(pet11);
        java.lang.String str13 = owner8.getTelephone();
        owner8.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str16 = owner8.getAddress();
        owner8.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet19 = null;
        owner8.addPet(pet19);
        org.springframework.samples.petclinic.owner.Visit visit22 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int23 = visit22.getId();
        visit22.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate26 = visit22.getDate();
        java.lang.String str27 = visit22.getDescription();
        org.springframework.validation.BindingResult bindingResult28 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes29 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = visitController1.processNewVisitForm(owner8, (int) (byte) 100, visit22, bindingResult28, redirectAttributes29);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertNotNull(localDate26);
        org.junit.Assert.assertNull(str27);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test232");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        java.lang.String str10 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test233");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.Integer int9 = owner0.getId();
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test234");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.lang.Integer int6 = visit0.getId();
        boolean boolean7 = visit0.isNew();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test235");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test236");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("");
        owner6.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner6.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner6.getPet("", false);
        java.lang.String str16 = owner6.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner6.getPets();
        boolean boolean18 = owner6.isNew();
        java.lang.Integer int19 = owner6.getId();
        java.lang.String str20 = owner6.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit22 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int23 = visit22.getId();
        visit22.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate26 = visit22.getDate();
        org.springframework.validation.BindingResult bindingResult27 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes28 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = visitController1.processNewVisitForm(owner6, (int) (byte) 0, visit22, bindingResult27, redirectAttributes28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 10 + "'", int19 == 10);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(int23);
        org.junit.Assert.assertNotNull(localDate26);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test237");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test238");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setId((java.lang.Integer) 10);
        java.lang.String str18 = visit14.getDescription();
        java.time.LocalDate localDate19 = visit14.getDate();
        java.lang.Integer int20 = visit14.getId();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNotNull(localDate19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test239");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        owner0.setAddress("hi!");
        owner0.setAddress("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test240");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        java.lang.String str4 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test241");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertNotNull(petList7);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test242");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        java.lang.String str6 = owner0.toString();
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test243");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test244");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.lang.Integer int13 = owner0.getId();
        java.lang.String str14 = owner0.toString();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test245");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str16 = owner0.getAddress();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test246");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        // The following exception was thrown during execution in test generation
        try {
            pet7.setId((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test247");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getLastName();
        java.lang.Class<?> wildcardClass6 = owner0.getClass();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test248");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList7);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test249");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", true);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test250");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setLastName("");
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test251");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        java.lang.String str13 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet17 = null;
        owner0.addPet(pet17);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test252");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getCity();
        java.lang.String str11 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("");
        java.lang.String str14 = owner0.toString();
        java.lang.String str15 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test253");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        visit0.setDescription("hi!");
        java.time.LocalDate localDate10 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate10);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test254");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        java.lang.String str14 = owner0.getTelephone();
        java.lang.String str15 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str15, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test255");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Class<?> wildcardClass11 = pet10.getClass();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test256");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet((java.lang.Integer) 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test257");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getLastName();
        owner0.setTelephone("hi!");
        java.lang.String str9 = owner0.getTelephone();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test258");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (byte) 1, (int) (short) 10, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test259");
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
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository20 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController21 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository20);
        java.lang.String str22 = visitController21.initNewVisitForm();
        java.time.LocalDate localDate23 = visitController21.minVisitDate();
        visit0.setDate(localDate23);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository25 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController26 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository25);
        java.lang.String str27 = visitController26.initNewVisitForm();
        java.lang.String str28 = visitController26.initNewVisitForm();
        java.time.LocalDate localDate29 = visitController26.minVisitDate();
        java.time.LocalDate localDate30 = visitController26.minVisitDate();
        visit0.setDate(localDate30);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str22, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str27, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str28, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate29);
        org.junit.Assert.assertNotNull(localDate30);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test260");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setId((java.lang.Integer) 10);
        java.lang.String str14 = visit10.getDescription();
        java.time.LocalDate localDate15 = visit10.getDate();
        java.time.LocalDate localDate16 = visit10.getDate();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 0, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNotNull(localDate16);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test261");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        java.lang.String str14 = owner0.toString();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test262");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        java.lang.String str9 = owner0.getTelephone();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test263");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        owner0.setId((java.lang.Integer) 1);
        java.lang.Integer int12 = owner0.getId();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test264");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        java.lang.String str14 = owner0.getTelephone();
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test265");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.lang.Integer int5 = owner0.getId();
        boolean boolean6 = owner0.isNew();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test266");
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
        java.lang.String str15 = owner0.getLastName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNotNull(petList14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test267");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test268");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) '#', (-1), strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test269");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = null;
        visit0.setDate(localDate4);
        java.time.LocalDate localDate6 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(localDate6);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test270");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test271");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        visit0.setDescription("hi!");
        java.lang.String str6 = visit0.getDescription();
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test272");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository14 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController15 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository14);
        java.lang.String str16 = visitController15.initNewVisitForm();
        java.time.LocalDate localDate17 = visitController15.minVisitDate();
        visit10.setDate(localDate17);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str16, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate17);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test273");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.toString();
        java.lang.Integer int7 = owner0.getId();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(int7);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test274");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", false);
        java.lang.String str13 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = null;
        owner0.addPet(pet14);
        owner0.setCity("pets/createOrUpdateVisitForm");
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test275");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("hi!", false);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test276");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(petList13);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test277");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList9 = owner0.getPets();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(petList9);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test278");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getCity();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test279");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.toString();
        owner0.setCity("");
        org.junit.Assert.assertNull(int5);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test280");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setFirstName("hi!");
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test281");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str4 = owner0.getAddress();
        java.lang.String str5 = owner0.getAddress();
        java.lang.Class<?> wildcardClass6 = owner0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test282");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 1);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test283");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList7 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(petList7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test284");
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
        // The following exception was thrown during execution in test generation
        try {
            pet15.setId((java.lang.Integer) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test285");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test286");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getCity();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test287");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) ' ', (int) (byte) 0, strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test288");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test289");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        owner0.setLastName("");
        java.lang.String str8 = owner0.getLastName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test290");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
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
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test291");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        java.lang.String str10 = owner0.toString();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test292");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        owner0.setAddress("hi!");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test293");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Class<?> wildcardClass1 = visit0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test294");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit11 = visitController1.loadPetWithVisit((int) '4', 0, strMap10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test295");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.String str5 = owner0.getLastName();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test296");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", false);
        owner0.setCity("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test297");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) (-1));
        java.lang.Class<?> wildcardClass10 = owner0.getClass();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test298");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit11 = visitController1.loadPetWithVisit((int) (short) 0, (-1), strMap10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test299");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test300");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test301");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        visit0.setDescription("hi!");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test302");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test303");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(petList12);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test304");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int7 = visit6.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int9 = visit8.getId();
        visit8.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate12 = visit8.getDate();
        visit6.setDate(localDate12);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        visit18.setId((java.lang.Integer) 10);
        java.lang.String str22 = visit18.getDescription();
        java.time.LocalDate localDate23 = visit18.getDate();
        visit14.setDate(localDate23);
        visit6.setDate(localDate23);
        visit0.setDate(localDate23);
        boolean boolean27 = visit0.isNew();
        java.lang.Integer int28 = visit0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNull(int28);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test305");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdateVisitForm");
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test306");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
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
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test307");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getCity();
        owner0.setFirstName("hi!");
        java.lang.String str6 = owner0.toString();
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test308");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str4 = owner0.getAddress();
        java.lang.String str5 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test309");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        java.time.LocalDate localDate2 = visit0.getDate();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNotNull(localDate2);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test310");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getAddress();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test311");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        owner0.setTelephone("hi!");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test312");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) (byte) 0, (int) (short) 1, strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test313");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        owner0.setCity("");
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test314");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test315");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) (-1));
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test316");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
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
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test317");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", true);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test318");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test319");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", true);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test320");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        java.lang.String str11 = owner0.getAddress();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test321");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        java.lang.String str5 = owner0.toString();
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test322");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        java.lang.String str14 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("");
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) (-1), visit18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test323");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.time.LocalDate localDate6 = visit0.getDate();
        visit0.setDescription("hi!");
        java.lang.String str9 = visit0.getDescription();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test324");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("pets/createOrUpdateVisitForm");
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertNull(pet6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test325");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet4 = null;
        owner0.addPet(pet4);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test326");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit2 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int3 = visit2.getId();
        visit2.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate6 = visit2.getDate();
        visit0.setDate(localDate6);
        java.lang.Integer int8 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit9 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int10 = visit9.getId();
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        visit11.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate15 = visit11.getDate();
        visit9.setDate(localDate15);
        org.springframework.samples.petclinic.owner.Visit visit17 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str18 = visit17.getDescription();
        visit17.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str22 = visit21.getDescription();
        visit21.setId((java.lang.Integer) 10);
        java.lang.String str25 = visit21.getDescription();
        java.time.LocalDate localDate26 = visit21.getDate();
        visit17.setDate(localDate26);
        visit9.setDate(localDate26);
        visit0.setDate(localDate26);
        java.lang.String str30 = visit0.getDescription();
        java.lang.String str31 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(int10);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNotNull(localDate26);
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertNull(str31);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test327");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit9 = visitController1.loadPetWithVisit((int) (short) -1, (int) 'a', strMap8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test328");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setTelephone("hi!");
        owner0.setAddress("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test329");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit6 = visitController1.loadPetWithVisit(0, 10, strMap5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test330");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        owner0.setCity("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test331");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str15 = visit14.getDescription();
        visit14.setId((java.lang.Integer) 10);
        java.lang.String str18 = visit14.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int22 = visit21.getId();
        visit21.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate25 = visit21.getDate();
        visit19.setDate(localDate25);
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str28 = visit27.getDescription();
        visit27.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit31 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str32 = visit31.getDescription();
        visit31.setId((java.lang.Integer) 10);
        java.lang.String str35 = visit31.getDescription();
        java.time.LocalDate localDate36 = visit31.getDate();
        visit27.setDate(localDate36);
        visit19.setDate(localDate36);
        visit14.setDate(localDate36);
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository40 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController41 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository40);
        java.lang.String str42 = visitController41.initNewVisitForm();
        java.lang.String str43 = visitController41.initNewVisitForm();
        java.time.LocalDate localDate44 = visitController41.minVisitDate();
        java.lang.String str45 = visitController41.initNewVisitForm();
        java.time.LocalDate localDate46 = visitController41.minVisitDate();
        visit14.setDate(localDate46);
        visit14.setDescription("hi!");
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(int20);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(str35);
        org.junit.Assert.assertNotNull(localDate36);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str42, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str43, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str45, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate46);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test332");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        owner0.setLastName("");
        owner0.setFirstName("hi!");
        owner0.setTelephone("");
        owner0.setLastName("");
        boolean boolean14 = owner0.isNew();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test333");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        visit0.setDescription("hi!");
        visit0.setDescription("");
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test334");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate7);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test335");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet14 = null;
        owner0.addPet(pet14);
        owner0.setTelephone("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList18 = owner0.getPets();
        java.lang.String str19 = owner0.getCity();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNotNull(petList18);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test336");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        java.lang.String str2 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit3 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str4 = visit3.getDescription();
        visit3.setDescription("hi!");
        visit3.setDescription("hi!");
        java.time.LocalDate localDate9 = visit3.getDate();
        visit0.setDate(localDate9);
        boolean boolean11 = visit0.isNew();
        java.time.LocalDate localDate12 = visit0.getDate();
        visit0.setDescription("");
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(localDate12);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test337");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.toString();
        owner0.setCity("");
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test338");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setFirstName("hi!");
        java.lang.Integer int10 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("");
        java.lang.String str13 = owner0.getFirstName();
        owner0.setFirstName("hi!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test339");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test340");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("", false);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test341");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        owner0.setLastName("");
        java.lang.String str10 = owner0.getLastName();
        owner0.setFirstName("");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test342");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getLastName();
        owner0.setTelephone("hi!");
        java.lang.String str9 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test343");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        owner0.setCity("");
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test344");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        boolean boolean9 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("pets/createOrUpdateVisitForm", false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test345");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getAddress();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test346");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test347");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test348");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str16 = owner0.getCity();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test349");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) 10);
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test350");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        java.lang.String str10 = owner0.getFirstName();
        java.lang.Integer int11 = owner0.getId();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test351");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test352");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        owner0.setAddress("");
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test353");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        owner0.setLastName("hi!");
        java.lang.String str15 = owner0.getTelephone();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList16 = owner0.getPets();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(petList16);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test354");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.lang.Integer int5 = owner0.getId();
        boolean boolean6 = owner0.isNew();
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getTelephone();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test355");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str10 = owner0.getTelephone();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test356");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        java.lang.String str8 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", true);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test357");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        owner0.setId((java.lang.Integer) 10);
        owner0.setTelephone("");
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test358");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        owner0.setFirstName("");
        java.lang.String str11 = owner0.getCity();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test359");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner7 = new org.springframework.samples.petclinic.owner.Owner();
        owner7.setLastName("");
        owner7.setCity("hi!");
        java.lang.String str12 = owner7.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner7.getPets();
        org.springframework.samples.petclinic.owner.Pet pet14 = null;
        owner7.addPet(pet14);
        boolean boolean16 = owner7.isNew();
        java.lang.String str17 = owner7.getTelephone();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str20 = visit19.getDescription();
        visit19.setDescription("hi!");
        visit19.setDescription("hi!");
        java.lang.String str25 = visit19.getDescription();
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = visitController1.processNewVisitForm(owner7, 10, visit19, bindingResult26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!" + "'", str12, "hi!");
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test360");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        java.lang.String str12 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test361");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        java.lang.Integer int7 = owner0.getId();
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test362");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet((java.lang.Integer) (-1));
        java.lang.String str9 = owner0.getFirstName();
        java.lang.String str10 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", false);
        java.lang.String str14 = owner0.toString();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test363");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getTelephone();
        java.lang.String str10 = owner0.getAddress();
        boolean boolean11 = owner0.isNew();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test364");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test365");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        java.lang.String str7 = owner0.getAddress();
        owner0.setCity("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("hi!");
        owner0.setId((java.lang.Integer) (-1));
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test366");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.Integer int8 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet9 = null;
        owner0.addPet(pet9);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test367");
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
        java.time.LocalDate localDate10 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertNotNull(localDate10);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test368");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.time.LocalDate localDate2 = visitController1.minVisitDate();
        org.junit.Assert.assertNotNull(localDate2);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test369");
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
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate13 = visit0.getDate();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate9);
        org.junit.Assert.assertNotNull(localDate13);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test370");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", true);
        owner0.setCity("hi!");
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test371");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.Integer int6 = owner0.getId();
        java.lang.Class<?> wildcardClass7 = owner0.getClass();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test372");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = visit0.getDate();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("");
        visit0.setDescription("");
        java.lang.Integer int10 = visit0.getId();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test373");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.lang.Integer int13 = owner0.getId();
        java.lang.String str14 = owner0.getTelephone();
        java.lang.String str15 = owner0.toString();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test374");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository8 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController9 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository8);
        java.lang.String str10 = visitController9.initNewVisitForm();
        java.lang.String str11 = visitController9.initNewVisitForm();
        java.time.LocalDate localDate12 = visitController9.minVisitDate();
        visit0.setDate(localDate12);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str11, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate12);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test375");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.toString();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("");
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("hi!");
        java.lang.String str12 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str12);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test376");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test377");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test378");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        java.lang.String str10 = owner0.getFirstName();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str13 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test379");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test380");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getTelephone();
        java.lang.String str7 = owner0.getTelephone();
        boolean boolean8 = owner0.isNew();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test381");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.toString();
        owner0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test382");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        java.lang.String str4 = visit0.getDescription();
        java.time.LocalDate localDate5 = visit0.getDate();
        java.time.LocalDate localDate6 = visit0.getDate();
        java.lang.String str7 = visit0.getDescription();
        java.lang.String str8 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 100);
        java.lang.Integer int11 = visit0.getId();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test383");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        owner0.setCity("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test384");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getFirstName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test385");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test386");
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
        java.lang.String str37 = visit0.getDescription();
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
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "hi!" + "'", str37, "hi!");
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test387");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        boolean boolean9 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        org.springframework.samples.petclinic.owner.Pet pet12 = null;
        owner0.addPet(pet12);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test388");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getAddress();
        owner0.setCity("hi!");
        java.lang.String str9 = owner0.getCity();
        owner0.setTelephone("hi!");
        java.lang.String str12 = owner0.toString();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test389");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("pets/createOrUpdateVisitForm");
        java.lang.String str6 = owner0.getLastName();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test390");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setFirstName("");
        java.lang.String str12 = owner0.toString();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test391");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        java.lang.Integer int5 = owner0.getId();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test392");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getAddress();
        owner0.setId((java.lang.Integer) (-1));
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList12 = owner0.getPets();
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(petList12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test393");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test394");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        owner0.setAddress("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test395");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getLastName();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test396");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str7 = owner0.getCity();
        java.lang.Integer int8 = owner0.getId();
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test397");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("pets/createOrUpdateVisitForm", true);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!", true);
        owner0.setLastName("");
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(pet8);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test398");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test399");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.Integer int6 = owner0.getId();
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test400");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.time.LocalDate localDate8 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertNotNull(localDate8);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test401");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setDescription("pets/createOrUpdateVisitForm");
        java.lang.Class<?> wildcardClass4 = visit0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test402");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        java.lang.String str4 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test403");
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
        java.lang.String str36 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit37 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str38 = visit37.getDescription();
        visit37.setDescription("hi!");
        java.time.LocalDate localDate41 = visit37.getDate();
        org.springframework.samples.petclinic.owner.Visit visit42 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int43 = visit42.getId();
        visit42.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate46 = visit42.getDate();
        java.time.LocalDate localDate47 = visit42.getDate();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository48 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController49 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository48);
        java.lang.String str50 = visitController49.initNewVisitForm();
        java.time.LocalDate localDate51 = visitController49.minVisitDate();
        visit42.setDate(localDate51);
        visit37.setDate(localDate51);
        visit0.setDate(localDate51);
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "hi!" + "'", str36, "hi!");
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(localDate41);
        org.junit.Assert.assertNull(int43);
        org.junit.Assert.assertNotNull(localDate46);
        org.junit.Assert.assertNotNull(localDate47);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str50, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate51);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test404");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str10 = owner0.getLastName();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "hi!" + "'", str10, "hi!");
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test405");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test406");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit(1, 1, strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test407");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        java.lang.String str6 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository7 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController8 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository7);
        java.lang.String str9 = visitController8.initNewVisitForm();
        java.time.LocalDate localDate10 = visitController8.minVisitDate();
        java.time.LocalDate localDate11 = visitController8.minVisitDate();
        java.time.LocalDate localDate12 = visitController8.minVisitDate();
        java.time.LocalDate localDate13 = visitController8.minVisitDate();
        visit0.setDate(localDate13);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str9, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate10);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNotNull(localDate12);
        org.junit.Assert.assertNotNull(localDate13);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test408");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet8 = owner0.getPet("", false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet8);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test409");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet6 = null;
        owner0.addPet(pet6);
        org.junit.Assert.assertNotNull(petList5);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test410");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setId((java.lang.Integer) (-1));
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test411");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        owner0.setLastName("");
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test412");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        java.lang.String str7 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 1);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test413");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        owner0.setTelephone("");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test414");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getFirstName();
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet((java.lang.Integer) 1);
        java.lang.String str14 = owner0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test415");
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
        java.lang.String str13 = owner8.getTelephone();
        owner8.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.Integer int16 = owner8.getId();
        owner8.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet21 = owner8.getPet("hi!", false);
        boolean boolean22 = owner8.isNew();
        org.springframework.samples.petclinic.owner.Visit visit24 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int25 = visit24.getId();
        org.springframework.samples.petclinic.owner.Visit visit26 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int27 = visit26.getId();
        visit26.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate30 = visit26.getDate();
        visit24.setDate(localDate30);
        java.lang.String str32 = visit24.getDescription();
        java.lang.String str33 = visit24.getDescription();
        java.lang.String str34 = visit24.getDescription();
        boolean boolean35 = visit24.isNew();
        org.springframework.validation.BindingResult bindingResult36 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes37 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str38 = visitController1.processNewVisitForm(owner8, (int) (short) 10, visit24, bindingResult36, redirectAttributes37);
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
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNull(int25);
        org.junit.Assert.assertNull(int27);
        org.junit.Assert.assertNotNull(localDate30);
        org.junit.Assert.assertNull(str32);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test416");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str8 = visit7.getDescription();
        visit7.setId((java.lang.Integer) 1);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test417");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!", false);
        java.lang.String str10 = owner0.toString();
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test418");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        owner0.setLastName("hi!");
        java.lang.String str14 = owner0.getTelephone();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test419");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("");
        owner6.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner6.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet15 = owner6.getPet("", false);
        java.lang.String str16 = owner6.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList17 = owner6.getPets();
        boolean boolean18 = owner6.isNew();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList19 = owner6.getPets();
        org.springframework.samples.petclinic.owner.Pet pet21 = owner6.getPet((java.lang.Integer) (-1));
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int24 = visit23.getId();
        java.lang.String str25 = visit23.getDescription();
        org.springframework.validation.BindingResult bindingResult26 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes27 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = visitController1.processNewVisitForm(owner6, (int) ' ', visit23, bindingResult26, redirectAttributes27);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(petList17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(petList19);
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test420");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        owner0.setFirstName("");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test421");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getFirstName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList10 = owner0.getPets();
        java.lang.String str11 = owner0.getTelephone();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(petList10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test422");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getLastName();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test423");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        java.lang.String str2 = visit0.getDescription();
        java.time.LocalDate localDate3 = visit0.getDate();
        java.lang.Class<?> wildcardClass4 = visit0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(str2);
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test424");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) (byte) 1, (int) '#', strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test425");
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
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNotNull(localDate11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(localDate22);
        org.junit.Assert.assertNotNull(localDate25);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test426");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getLastName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test427");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getCity();
        java.lang.String str4 = owner0.getLastName();
        java.lang.String str5 = owner0.toString();
        java.lang.String str6 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test428");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getCity();
        java.lang.String str12 = owner0.getCity();
        java.lang.Class<?> wildcardClass13 = owner0.getClass();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test429");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        java.lang.String str5 = owner0.toString();
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("pets/createOrUpdateVisitForm");
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test430");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        org.springframework.samples.petclinic.owner.Owner owner6 = new org.springframework.samples.petclinic.owner.Owner();
        owner6.setLastName("");
        owner6.setId((java.lang.Integer) 10);
        owner6.setCity("");
        boolean boolean13 = owner6.isNew();
        owner6.setLastName("");
        java.lang.String str16 = owner6.getLastName();
        java.lang.String str17 = owner6.getAddress();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int20 = visit19.getId();
        visit19.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate23 = null;
        visit19.setDate(localDate23);
        visit19.setId((java.lang.Integer) 10);
        visit19.setDescription("hi!");
        org.springframework.validation.BindingResult bindingResult29 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes30 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str31 = visitController1.processNewVisitForm(owner6, 100, visit19, bindingResult29, redirectAttributes30);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNull(int20);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test431");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        java.lang.String str6 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test432");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        boolean boolean8 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet((java.lang.Integer) 100);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test433");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        java.lang.String str3 = owner0.getCity();
        owner0.setFirstName("hi!");
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test434");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate8 = visitController1.minVisitDate();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate8);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test435");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        owner0.setId((java.lang.Integer) 10);
        java.lang.String str4 = owner0.getAddress();
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test436");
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
        java.lang.Integer int12 = visit11.getId();
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int14 = visit13.getId();
        visit13.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate17 = visit13.getDate();
        visit11.setDate(localDate17);
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str20 = visit19.getDescription();
        visit19.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str24 = visit23.getDescription();
        visit23.setId((java.lang.Integer) 10);
        java.lang.String str27 = visit23.getDescription();
        java.time.LocalDate localDate28 = visit23.getDate();
        visit19.setDate(localDate28);
        visit11.setDate(localDate28);
        org.springframework.samples.petclinic.owner.Visit visit31 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int32 = visit31.getId();
        visit31.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate35 = visit31.getDate();
        visit11.setDate(localDate35);
        visit0.setDate(localDate35);
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int9);
        org.junit.Assert.assertNotNull(localDate10);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNotNull(localDate28);
        org.junit.Assert.assertNull(int32);
        org.junit.Assert.assertNotNull(localDate35);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test437");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.lang.String str4 = visitController1.initNewVisitForm();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate6 = visitController1.minVisitDate();
        java.time.LocalDate localDate7 = visitController1.minVisitDate();
        java.lang.String str8 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner9 = new org.springframework.samples.petclinic.owner.Owner();
        owner9.setLastName("");
        java.lang.String str12 = owner9.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet14 = owner9.getPet((java.lang.Integer) 100);
        owner9.setTelephone("pets/createOrUpdateVisitForm");
        owner9.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str21 = visit20.getDescription();
        visit20.setDescription("hi!");
        visit20.setDescription("hi!");
        visit20.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository28 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController29 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository28);
        java.lang.String str30 = visitController29.initNewVisitForm();
        java.lang.String str31 = visitController29.initNewVisitForm();
        java.time.LocalDate localDate32 = visitController29.minVisitDate();
        visit20.setDate(localDate32);
        java.time.LocalDate localDate34 = visit20.getDate();
        org.springframework.validation.BindingResult bindingResult35 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes36 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str37 = visitController1.processNewVisitForm(owner9, (int) (byte) -1, visit20, bindingResult35, redirectAttributes36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str4, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNotNull(localDate7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str8, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNull(pet14);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str30, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str31, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate32);
        org.junit.Assert.assertNotNull(localDate34);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test438");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = new org.springframework.samples.petclinic.owner.Owner();
        owner8.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet13 = owner8.getPet("", true);
        java.lang.String str14 = owner8.getLastName();
        java.lang.String str15 = owner8.getLastName();
        boolean boolean16 = owner8.isNew();
        org.springframework.samples.petclinic.owner.Visit visit18 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str19 = visit18.getDescription();
        visit18.setId((java.lang.Integer) 10);
        java.lang.String str22 = visit18.getDescription();
        java.time.LocalDate localDate23 = visit18.getDate();
        java.time.LocalDate localDate24 = visit18.getDate();
        java.lang.String str25 = visit18.getDescription();
        java.lang.String str26 = visit18.getDescription();
        org.springframework.validation.BindingResult bindingResult27 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes28 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = visitController1.processNewVisitForm(owner8, 1, visit18, bindingResult27, redirectAttributes28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(localDate23);
        org.junit.Assert.assertNotNull(localDate24);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str26);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test439");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        java.lang.String str7 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test440");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate15 = null;
        visit14.setDate(localDate15);
        java.time.LocalDate localDate17 = null;
        visit14.setDate(localDate17);
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 1, visit14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi!" + "'", str8, "hi!");
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test441");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        owner0.setFirstName("");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test442");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.lang.String str11 = owner0.getCity();
        owner0.setId((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet14 = null;
        owner0.addPet(pet14);
        java.lang.Integer int16 = owner0.getId();
        java.lang.Class<?> wildcardClass17 = owner0.getClass();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 100 + "'", int16 == 100);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test443");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.getAddress();
        java.lang.Integer int7 = owner0.getId();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(int7);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test444");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        boolean boolean1 = owner0.isNew();
        java.lang.Integer int2 = owner0.getId();
        owner0.setFirstName("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        owner0.setCity("hi!");
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList8 = owner0.getPets();
        owner0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNull(int2);
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNotNull(petList8);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test445");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getTelephone();
        owner0.setId((java.lang.Integer) (-1));
        java.lang.String str10 = owner0.getCity();
        java.lang.String str11 = owner0.getFirstName();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test446");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList6 = owner0.getPets();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        boolean boolean9 = owner0.isNew();
        owner0.setCity("pets/createOrUpdateVisitForm");
        java.lang.String str12 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertNotNull(petList6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str12, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test447");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        owner0.setId((java.lang.Integer) 100);
        owner0.setAddress("hi!");
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test448");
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
        owner0.setId((java.lang.Integer) 0);
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet18);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test449");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setAddress("");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str7 = visit6.getDescription();
        visit6.setDescription("hi!");
        visit6.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit12 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int13 = visit12.getId();
        org.springframework.samples.petclinic.owner.Visit visit14 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int15 = visit14.getId();
        visit14.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate18 = visit14.getDate();
        visit12.setDate(localDate18);
        org.springframework.samples.petclinic.owner.Visit visit20 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str21 = visit20.getDescription();
        visit20.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit24 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str25 = visit24.getDescription();
        visit24.setId((java.lang.Integer) 10);
        java.lang.String str28 = visit24.getDescription();
        java.time.LocalDate localDate29 = visit24.getDate();
        visit20.setDate(localDate29);
        visit12.setDate(localDate29);
        visit6.setDate(localDate29);
        boolean boolean33 = visit6.isNew();
        java.lang.String str34 = visit6.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(int13);
        org.junit.Assert.assertNull(int15);
        org.junit.Assert.assertNotNull(localDate18);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNotNull(localDate29);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "hi!" + "'", str34, "hi!");
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test450");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        java.lang.String str4 = owner0.toString();
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test451");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", false);
        java.lang.String str13 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet14 = null;
        owner0.addPet(pet14);
        java.lang.String str16 = owner0.getAddress();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test452");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        owner0.setTelephone("hi!");
        java.lang.String str12 = owner0.toString();
        java.lang.String str13 = owner0.getFirstName();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test453");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        org.springframework.samples.petclinic.owner.Pet pet6 = owner0.getPet("pets/createOrUpdateVisitForm");
        owner0.setCity("");
        org.junit.Assert.assertNull(pet6);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test454");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setTelephone("hi!");
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("", false);
        java.lang.Integer int8 = owner0.getId();
        java.lang.String str9 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = null;
        owner0.addPet(pet10);
        owner0.setFirstName("hi!");
        java.lang.String str14 = owner0.getCity();
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi!" + "'", str9, "hi!");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test455");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = null;
        visit0.setDate(localDate4);
        visit0.setId((java.lang.Integer) 10);
        visit0.setDescription("hi!");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository10 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController11 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository10);
        java.lang.String str12 = visitController11.initNewVisitForm();
        java.time.LocalDate localDate13 = visitController11.minVisitDate();
        java.lang.String str14 = visitController11.initNewVisitForm();
        java.time.LocalDate localDate15 = visitController11.minVisitDate();
        visit0.setDate(localDate15);
        java.lang.Class<?> wildcardClass17 = visit0.getClass();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str12, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str14, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test456");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", false);
        java.lang.String str13 = owner0.getCity();
        java.lang.String str14 = owner0.getTelephone();
        java.lang.String str15 = owner0.getCity();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test457");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        java.lang.String str8 = owner0.getFirstName();
        boolean boolean9 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNull(pet12);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test458");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        java.lang.String str4 = visit0.getDescription();
        java.lang.String str5 = visit0.getDescription();
        java.lang.String str6 = visit0.getDescription();
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test459");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        java.lang.String str5 = owner0.getCity();
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getCity();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test460");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.String str6 = owner0.getAddress();
        owner0.setId((java.lang.Integer) 0);
        java.lang.String str9 = owner0.getAddress();
        java.lang.Integer int10 = owner0.getId();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test461");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        java.lang.String str6 = owner0.toString();
        java.lang.String str7 = owner0.getLastName();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test462");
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
        java.time.LocalDate localDate20 = visit0.getDate();
        visit0.setDescription("hi!");
        boolean boolean23 = visit0.isNew();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNull(int3);
        org.junit.Assert.assertNotNull(localDate6);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNotNull(localDate20);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test463");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.lang.String str5 = visitController1.initNewVisitForm();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.util.Map<java.lang.String, java.lang.Object> strMap9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit10 = visitController1.loadPetWithVisit((int) (short) 100, 1, strMap9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str5, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test464");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        org.springframework.samples.petclinic.owner.Pet pet1 = null;
        owner0.addPet(pet1);
        owner0.setId((java.lang.Integer) 100);
        boolean boolean5 = owner0.isNew();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test465");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        java.lang.String str8 = owner0.getCity();
        java.lang.String str9 = owner0.toString();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str8);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test466");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        java.lang.String str11 = owner0.getFirstName();
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str11, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test467");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.Integer int5 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 1);
        owner0.setAddress("hi!");
        boolean boolean10 = owner0.isNew();
        org.junit.Assert.assertNull(int5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test468");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.toString();
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test469");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        visit0.setDescription("hi!");
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int1);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test470");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("");
        // The following exception was thrown during execution in test generation
        try {
            pet11.setId((java.lang.Integer) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"o\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test471");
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
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner8.addPet(pet11);
        java.lang.String str13 = owner8.getTelephone();
        owner8.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.Integer int16 = owner8.getId();
        owner8.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet21 = owner8.getPet("hi!", false);
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int24 = visit23.getId();
        visit23.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate27 = visit23.getDate();
        org.springframework.samples.petclinic.owner.Visit visit28 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str29 = visit28.getDescription();
        visit28.setDescription("hi!");
        visit28.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit34 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int35 = visit34.getId();
        org.springframework.samples.petclinic.owner.Visit visit36 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int37 = visit36.getId();
        visit36.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate40 = visit36.getDate();
        visit34.setDate(localDate40);
        org.springframework.samples.petclinic.owner.Visit visit42 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str43 = visit42.getDescription();
        visit42.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit46 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str47 = visit46.getDescription();
        visit46.setId((java.lang.Integer) 10);
        java.lang.String str50 = visit46.getDescription();
        java.time.LocalDate localDate51 = visit46.getDate();
        visit42.setDate(localDate51);
        visit34.setDate(localDate51);
        visit28.setDate(localDate51);
        visit23.setDate(localDate51);
        org.springframework.validation.BindingResult bindingResult56 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes57 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str58 = visitController1.processNewVisitForm(owner8, (int) (short) 1, visit23, bindingResult56, redirectAttributes57);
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
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNull(pet21);
        org.junit.Assert.assertNull(int24);
        org.junit.Assert.assertNotNull(localDate27);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNull(int35);
        org.junit.Assert.assertNull(int37);
        org.junit.Assert.assertNotNull(localDate40);
        org.junit.Assert.assertNull(str43);
        org.junit.Assert.assertNull(str47);
        org.junit.Assert.assertNull(str50);
        org.junit.Assert.assertNotNull(localDate51);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test472");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getAddress();
        owner0.setTelephone("");
        owner0.setTelephone("pets/createOrUpdateVisitForm");
        java.lang.String str13 = owner0.getTelephone();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test473");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        java.lang.String str10 = owner0.getCity();
        org.springframework.samples.petclinic.owner.Pet pet12 = owner0.getPet((java.lang.Integer) 100);
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList13 = owner0.getPets();
        owner0.setId((java.lang.Integer) 10);
        java.lang.Integer int16 = owner0.getId();
        java.lang.String str17 = owner0.getAddress();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(str10);
        org.junit.Assert.assertNull(pet12);
        org.junit.Assert.assertNotNull(petList13);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str17, "pets/createOrUpdateVisitForm");
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test474");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet("", true);
        java.lang.String str6 = owner0.getLastName();
        java.lang.String str7 = owner0.getLastName();
        boolean boolean8 = owner0.isNew();
        java.lang.String str9 = owner0.getFirstName();
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test475");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("hi!");
        java.lang.String str6 = visit0.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit7 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str8 = visit7.getDescription();
        visit7.setDescription("hi!");
        visit7.setDescription("");
        visit7.setDescription("");
        org.springframework.samples.petclinic.owner.Visit visit15 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int16 = visit15.getId();
        java.time.LocalDate localDate17 = visit15.getDate();
        visit7.setDate(localDate17);
        visit0.setDate(localDate17);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "hi!" + "'", str6, "hi!");
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(int16);
        org.junit.Assert.assertNotNull(localDate17);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test476");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.Integer int8 = owner0.getId();
        boolean boolean9 = owner0.isNew();
        java.lang.String str10 = owner0.getFirstName();
        org.springframework.samples.petclinic.owner.Pet pet13 = owner0.getPet("hi!", true);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str10, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet13);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test477");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setCity("");
        java.lang.String str5 = owner0.getLastName();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "hi!" + "'", str5, "hi!");
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test478");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        owner0.setAddress("pets/createOrUpdateVisitForm");
        owner0.setId((java.lang.Integer) (-1));
        java.lang.Integer int12 = owner0.getId();
        java.lang.String str13 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet15 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str13, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet15);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test479");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        owner0.setCity("hi!");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("", false);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test480");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setDescription("hi!");
        visit0.setDescription("");
        java.lang.String str6 = visit0.getDescription();
        java.lang.String str7 = visit0.getDescription();
        java.lang.Integer int8 = visit0.getId();
        org.springframework.samples.petclinic.owner.Visit visit9 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int10 = visit9.getId();
        visit9.setId((java.lang.Integer) 0);
        java.lang.String str13 = visit9.getDescription();
        visit9.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit16 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int17 = visit16.getId();
        java.lang.String str18 = visit16.getDescription();
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str20 = visit19.getDescription();
        visit19.setDescription("hi!");
        visit19.setDescription("hi!");
        java.time.LocalDate localDate25 = visit19.getDate();
        visit16.setDate(localDate25);
        org.springframework.samples.petclinic.owner.Visit visit27 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int28 = visit27.getId();
        visit27.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate31 = visit27.getDate();
        java.time.LocalDate localDate32 = visit27.getDate();
        visit16.setDate(localDate32);
        visit9.setDate(localDate32);
        org.springframework.samples.petclinic.owner.Visit visit35 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str36 = visit35.getDescription();
        visit35.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit39 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int40 = visit39.getId();
        org.springframework.samples.petclinic.owner.Visit visit41 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int42 = visit41.getId();
        visit41.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate45 = visit41.getDate();
        visit39.setDate(localDate45);
        org.springframework.samples.petclinic.owner.Visit visit47 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int48 = visit47.getId();
        org.springframework.samples.petclinic.owner.Visit visit49 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int50 = visit49.getId();
        visit49.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate53 = visit49.getDate();
        visit47.setDate(localDate53);
        org.springframework.samples.petclinic.owner.Visit visit55 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str56 = visit55.getDescription();
        visit55.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit59 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str60 = visit59.getDescription();
        visit59.setId((java.lang.Integer) 10);
        java.lang.String str63 = visit59.getDescription();
        java.time.LocalDate localDate64 = visit59.getDate();
        visit55.setDate(localDate64);
        visit47.setDate(localDate64);
        java.time.LocalDate localDate67 = visit47.getDate();
        visit39.setDate(localDate67);
        visit35.setDate(localDate67);
        visit9.setDate(localDate67);
        visit0.setDate(localDate67);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNull(int8);
        org.junit.Assert.assertNull(int10);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNull(int17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNull(int28);
        org.junit.Assert.assertNotNull(localDate31);
        org.junit.Assert.assertNotNull(localDate32);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertNull(int40);
        org.junit.Assert.assertNull(int42);
        org.junit.Assert.assertNotNull(localDate45);
        org.junit.Assert.assertNull(int48);
        org.junit.Assert.assertNull(int50);
        org.junit.Assert.assertNotNull(localDate53);
        org.junit.Assert.assertNull(str56);
        org.junit.Assert.assertNull(str60);
        org.junit.Assert.assertNull(str63);
        org.junit.Assert.assertNotNull(localDate64);
        org.junit.Assert.assertNotNull(localDate67);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test481");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        owner0.setTelephone("");
        boolean boolean7 = owner0.isNew();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test482");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.lang.String str3 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.util.Map<java.lang.String, java.lang.Object> strMap7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.owner.Visit visit8 = visitController1.loadPetWithVisit((-1), (int) (byte) 100, strMap7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.owner.OwnerRepository.findById(java.lang.Integer)\" because \"this.owners\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str3, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate4);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test483");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int1 = visit0.getId();
        visit0.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate4 = visit0.getDate();
        org.springframework.samples.petclinic.owner.Visit visit5 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str6 = visit5.getDescription();
        visit5.setDescription("hi!");
        visit5.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit11 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int12 = visit11.getId();
        org.springframework.samples.petclinic.owner.Visit visit13 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int14 = visit13.getId();
        visit13.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate17 = visit13.getDate();
        visit11.setDate(localDate17);
        org.springframework.samples.petclinic.owner.Visit visit19 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str20 = visit19.getDescription();
        visit19.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit23 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str24 = visit23.getDescription();
        visit23.setId((java.lang.Integer) 10);
        java.lang.String str27 = visit23.getDescription();
        java.time.LocalDate localDate28 = visit23.getDate();
        visit19.setDate(localDate28);
        visit11.setDate(localDate28);
        visit5.setDate(localDate28);
        visit0.setDate(localDate28);
        java.lang.String str33 = visit0.getDescription();
        org.junit.Assert.assertNull(int1);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(int12);
        org.junit.Assert.assertNull(int14);
        org.junit.Assert.assertNotNull(localDate17);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNotNull(localDate28);
        org.junit.Assert.assertNull(str33);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test484");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test485");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getCity();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Visit visit8 = new org.springframework.samples.petclinic.owner.Visit();
        java.time.LocalDate localDate9 = visit8.getDate();
        // The following exception was thrown during execution in test generation
        try {
            owner0.addVisit((java.lang.Integer) 10, visit8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid Pet identifier!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
        org.junit.Assert.assertNotNull(localDate9);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test486");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setCity("hi!");
        owner0.setLastName("");
        java.lang.Integer int7 = owner0.getId();
        owner0.setTelephone("");
        org.springframework.samples.petclinic.owner.Pet pet11 = owner0.getPet("hi!");
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(int7);
        org.junit.Assert.assertNull(pet11);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test487");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        org.springframework.samples.petclinic.owner.Pet pet3 = null;
        owner0.addPet(pet3);
        java.lang.String str5 = owner0.getTelephone();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        java.lang.String str8 = owner0.getAddress();
        owner0.setLastName("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Pet pet11 = null;
        owner0.addPet(pet11);
        org.springframework.samples.petclinic.owner.Pet pet14 = owner0.getPet((java.lang.Integer) 0);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertNull(pet14);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test488");
        org.springframework.samples.petclinic.owner.Visit visit0 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str1 = visit0.getDescription();
        visit0.setId((java.lang.Integer) 10);
        visit0.setDescription("pets/createOrUpdateVisitForm");
        org.springframework.samples.petclinic.owner.Visit visit6 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str7 = visit6.getDescription();
        visit6.setDescription("hi!");
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setId((java.lang.Integer) 10);
        java.lang.String str14 = visit10.getDescription();
        java.time.LocalDate localDate15 = visit10.getDate();
        visit6.setDate(localDate15);
        java.time.LocalDate localDate17 = visit6.getDate();
        visit0.setDate(localDate17);
        org.junit.Assert.assertNull(str1);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNotNull(localDate17);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test489");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList5 = owner0.getPets();
        java.lang.Integer int6 = owner0.getId();
        java.lang.String str7 = owner0.toString();
        org.junit.Assert.assertNotNull(petList5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test490");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet8 = null;
        owner0.addPet(pet8);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test491");
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository0 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController1 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository0);
        java.lang.String str2 = visitController1.initNewVisitForm();
        java.time.LocalDate localDate3 = visitController1.minVisitDate();
        java.time.LocalDate localDate4 = visitController1.minVisitDate();
        java.time.LocalDate localDate5 = visitController1.minVisitDate();
        java.lang.String str6 = visitController1.initNewVisitForm();
        java.lang.String str7 = visitController1.initNewVisitForm();
        org.springframework.samples.petclinic.owner.Owner owner8 = null;
        org.springframework.samples.petclinic.owner.Visit visit10 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str11 = visit10.getDescription();
        visit10.setId((java.lang.Integer) 10);
        java.lang.String str14 = visit10.getDescription();
        java.time.LocalDate localDate15 = visit10.getDate();
        org.springframework.samples.petclinic.owner.Visit visit16 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.String str17 = visit16.getDescription();
        visit16.setDescription("hi!");
        java.time.LocalDate localDate20 = visit16.getDate();
        org.springframework.samples.petclinic.owner.Visit visit21 = new org.springframework.samples.petclinic.owner.Visit();
        java.lang.Integer int22 = visit21.getId();
        visit21.setId((java.lang.Integer) 0);
        java.time.LocalDate localDate25 = visit21.getDate();
        java.time.LocalDate localDate26 = visit21.getDate();
        org.springframework.samples.petclinic.owner.OwnerRepository ownerRepository27 = null;
        org.springframework.samples.petclinic.owner.VisitController visitController28 = new org.springframework.samples.petclinic.owner.VisitController(ownerRepository27);
        java.lang.String str29 = visitController28.initNewVisitForm();
        java.time.LocalDate localDate30 = visitController28.minVisitDate();
        visit21.setDate(localDate30);
        visit16.setDate(localDate30);
        visit10.setDate(localDate30);
        org.springframework.validation.BindingResult bindingResult34 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes35 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = visitController1.processNewVisitForm(owner8, (int) '4', visit10, bindingResult34, redirectAttributes35);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.validation.BindingResult.hasErrors()\" because \"result\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str2, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate3);
        org.junit.Assert.assertNotNull(localDate4);
        org.junit.Assert.assertNotNull(localDate5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str6, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str7, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNotNull(localDate15);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(localDate20);
        org.junit.Assert.assertNull(int22);
        org.junit.Assert.assertNotNull(localDate25);
        org.junit.Assert.assertNotNull(localDate26);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "pets/createOrUpdateVisitForm" + "'", str29, "pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNotNull(localDate30);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test492");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.String str6 = owner0.getFirstName();
        java.lang.String str7 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet10 = owner0.getPet("", true);
        owner0.setCity("hi!");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(pet10);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test493");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        owner0.setId((java.lang.Integer) 100);
        owner0.setAddress("hi!");
        java.lang.Class<?> wildcardClass17 = owner0.getClass();
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test494");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        owner0.setCity("");
        boolean boolean7 = owner0.isNew();
        java.lang.String str8 = owner0.getLastName();
        java.lang.String str9 = owner0.toString();
        java.lang.String str10 = owner0.getLastName();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test495");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet("hi!", true);
        owner0.setTelephone("");
        owner0.setFirstName("");
        org.junit.Assert.assertNull(pet7);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test496");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        java.lang.String str1 = owner0.toString();
        owner0.setId((java.lang.Integer) 100);
        java.lang.String str4 = owner0.toString();
        java.lang.String str5 = owner0.getFirstName();
        owner0.setLastName("hi!");
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test497");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        java.lang.String str3 = owner0.getAddress();
        org.springframework.samples.petclinic.owner.Pet pet5 = owner0.getPet((java.lang.Integer) 100);
        org.springframework.samples.petclinic.owner.Pet pet7 = owner0.getPet((java.lang.Integer) 0);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("");
        java.lang.String str10 = owner0.toString();
        owner0.setFirstName("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNull(pet5);
        org.junit.Assert.assertNull(pet7);
        org.junit.Assert.assertNull(pet9);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test498");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        owner0.setLastName("");
        boolean boolean12 = owner0.isNew();
        owner0.setLastName("hi!");
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test499");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("");
        owner0.setId((java.lang.Integer) 10);
        org.springframework.samples.petclinic.owner.Pet pet5 = null;
        owner0.addPet(pet5);
        org.springframework.samples.petclinic.owner.Pet pet9 = owner0.getPet("", false);
        java.lang.String str10 = owner0.getLastName();
        java.util.List<org.springframework.samples.petclinic.owner.Pet> petList11 = owner0.getPets();
        boolean boolean12 = owner0.isNew();
        java.lang.Integer int13 = owner0.getId();
        java.lang.String str14 = owner0.getTelephone();
        org.springframework.samples.petclinic.owner.Pet pet16 = owner0.getPet((java.lang.Integer) (-1));
        owner0.setCity("pets/createOrUpdateVisitForm");
        org.junit.Assert.assertNull(pet9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(petList11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(pet16);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VisitControllerRandoopTest0.test500");
        org.springframework.samples.petclinic.owner.Owner owner0 = new org.springframework.samples.petclinic.owner.Owner();
        owner0.setLastName("hi!");
        owner0.setAddress("hi!");
        java.lang.String str5 = owner0.getFirstName();
        java.lang.Integer int6 = owner0.getId();
        org.springframework.samples.petclinic.owner.Pet pet7 = null;
        owner0.addPet(pet7);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(int6);
    }
}

