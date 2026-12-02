package org.springframework.samples.petclinic.vet;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class VetControllerRandoopTest0 {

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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test01");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test02");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (byte) 10, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test03");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        java.lang.Class<?> wildcardClass2 = vetController1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test04");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        // The following exception was thrown during execution in test generation
        try {
            org.springframework.samples.petclinic.vet.Vets vets2 = vetController1.showResourcesVetList();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll()\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test05");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (short) 1, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test06");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (byte) 100, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test07");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (byte) 1, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test08");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (byte) -1, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test09");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) '4', model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test10");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList(0, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test11");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((-1), model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test12");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (short) 0, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test13");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (short) 10, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test14");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList(1, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test15");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) ' ', model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test16");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (short) -1, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test17");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (short) 100, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test18");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) (byte) 0, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test19");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList(100, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test20");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList(10, model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test21");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) '#', model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "VetControllerRandoopTest0.test22");
        org.springframework.samples.petclinic.vet.VetRepository vetRepository0 = null;
        org.springframework.samples.petclinic.vet.VetController vetController1 = new org.springframework.samples.petclinic.vet.VetController(vetRepository0);
        org.springframework.ui.Model model3 = null;
        org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = vetController1.showVetList((int) 'a', model3, redirectAttributes4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.springframework.samples.petclinic.vet.VetRepository.findAll(org.springframework.data.domain.Pageable)\" because \"this.vetRepository\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }
}

