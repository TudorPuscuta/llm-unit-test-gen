package org.apache.commons.cli;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class OptionGroupRandoopTest0 {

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
    public void test0001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0001");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0002");
        int int0 = org.apache.commons.cli.Option.UNLIMITED_VALUES;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-2) + "'", int0 == (-2));
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0003");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0004");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup5 = optionGroup0.addOption(option4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection3);
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0005");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0006");
        int int0 = org.apache.commons.cli.Option.UNINITIALIZED;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-1) + "'", int0 == (-1));
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0007");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        java.lang.Class<?> wildcardClass8 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0008");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup5 = optionGroup0.addOption(option4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0009");
        org.apache.commons.cli.Option[] optionArray0 = org.apache.commons.cli.Option.EMPTY_ARRAY;
        org.junit.Assert.assertNotNull(optionArray0);
        org.junit.Assert.assertArrayEquals(optionArray0, new org.apache.commons.cli.Option[] {});
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0010");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0011");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.lang.Class<?> wildcardClass4 = optionGroup0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0012");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0013");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.lang.Class<?> wildcardClass6 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0014");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = builder3.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0015");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup8 = optionGroup0.addOption(option7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0016");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.Class<?> wildcardClass5 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0017");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0018");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0019");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0020");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup9 = optionGroup0.addOption(option8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0021");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder5.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0022");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "hi!", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0023");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        java.lang.Class<?> wildcardClass9 = builder8.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0024");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder10 = builder5.valueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0025");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.lang.Class<?> wildcardClass7 = optionGroup0.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0026");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0027");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0028");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0029");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0030");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0031");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator('4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder8.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0032");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.numberOfArgs((int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder8.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0033");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0034");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "[]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0035");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder0.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0036");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strCollection5);
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0037");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        org.apache.commons.cli.Option option9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup10 = optionGroup0.addOption(option9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strCollection8);
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0038");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        org.apache.commons.cli.Option option11 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup12 = optionGroup0.addOption(option11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(strCollection10);
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0039");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0040");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated(deprecatedAttributes9);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0041");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0042");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.lang.String str6 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0043");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0044");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0045");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder0.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0046");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0047");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0048");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0049");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "hi!", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0050");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option7 = builder6.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0051");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option5 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup6 = optionGroup0.addOption(option5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(optionCollection4);
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0052");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder5.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0053");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.argName("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder9.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0054");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder7.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0055");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder10.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0056");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0057");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup8 = optionGroup0.addOption(option7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0058");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[]", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0059");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0060");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder7.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0061");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0062");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertNotNull(strCollection7);
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0063");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[]", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0064");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup5 = optionGroup0.addOption(option4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0065");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.argName("[]");
        java.lang.Class<?> wildcardClass10 = builder2.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0066");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.lang.String str6 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0067");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder5 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0068");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0069");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0070");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0071");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        java.lang.Class<?> wildcardClass9 = strCollection8.getClass();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0072");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.lang.String str5 = optionGroup0.toString();
        java.lang.String str6 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0073");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.since("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0074");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = builder0.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0075");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder9.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0076");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        boolean boolean10 = optionGroup0.isSelected();
        java.lang.String str11 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str11);
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0077");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0078");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0079");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated(deprecatedAttributes10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder13 = builder9.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0080");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder2.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0081");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.valueSeparator('4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder2.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0082");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(optionCollection4);
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0083");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup4 = optionGroup0.addOption(option3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0084");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "[]", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0085");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0086");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        boolean boolean9 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0087");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.argName("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder2.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0088");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = builder2.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0089");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "hi!", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0090");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.lang.Class<?> wildcardClass8 = optionGroup0.getClass();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0091");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder10.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0092");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0093");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "hi!", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0094");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        org.apache.commons.cli.Option option8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup9 = optionGroup0.addOption(option8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0095");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0096");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder9.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0097");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0098");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("hi!");
        org.apache.commons.cli.Option.Builder builder13 = builder11.hasArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option14 = builder13.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0099");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder9.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0100");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = builder2.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0101");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "[]", false, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0102");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0103");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0104");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        boolean boolean4 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.Class<?> wildcardClass6 = optionGroup0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0105");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.lang.String str9 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup11 = optionGroup0.addOption(option10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNull(str9);
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0106");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(optionCollection4);
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0107");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder4.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0108");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup9 = optionGroup0.addOption(option8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0109");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.lang.String str5 = optionGroup0.toString();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0110");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0111");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", false, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0112");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0113");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0114");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0115");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder8 = builder4.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0116");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder9.option("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0117");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[]", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0118");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.argName("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder8.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0119");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder5.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0120");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated(deprecatedAttributes10);
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator('#');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0121");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0122");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.String str5 = optionGroup0.getSelected();
        org.apache.commons.cli.Option option6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup7 = optionGroup0.addOption(option6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(str5);
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0123");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[]", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0124");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = builder3.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0125");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0126");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        int int21 = option20.getArgs();
        java.lang.String str22 = option20.getArgName();
        java.util.List<java.lang.String> strList23 = option20.getValuesList();
        java.lang.String str24 = option20.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option20.getDeprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder10.deprecated(deprecatedAttributes25);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertNotNull(strList23);
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0127");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "hi!", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0128");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0129");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder7.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0130");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        option9.setArgs((int) (byte) -1);
        boolean boolean14 = option9.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0131");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.desc("");
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder12.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0132");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0133");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0134");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        boolean boolean4 = optionGroup0.isSelected();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0135");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0136");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        java.lang.Class<?> wildcardClass11 = builder10.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0137");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        boolean boolean9 = optionGroup0.isRequired();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0138");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        java.lang.Class<?> wildcardClass4 = builder2.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0139");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        int int11 = option9.getId();
        option9.setLongOpt("hi!");
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 104 + "'", int11 == 104);
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0140");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strCollection6);
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0141");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder11 = builder10.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0142");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder8.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0143");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.lang.String str13 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(strCollection10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0144");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder11 = builder7.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0145");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder2.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0146");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        boolean boolean9 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0147");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        java.lang.String str20 = option9.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0148");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder12 = builder5.desc("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder12.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0149");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", true, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0150");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        boolean boolean15 = optionGroup14.isSelected();
        boolean boolean16 = optionGroup14.isSelected();
        boolean boolean17 = option13.equals((java.lang.Object) optionGroup14);
        java.lang.String str18 = option13.getDescription();
        optionGroup0.setSelected(option13);
        // The following exception was thrown during execution in test generation
        try {
            option13.processValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0151");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        java.lang.Class<?> wildcardClass12 = builder10.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0152");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder14.deprecated();
        org.apache.commons.cli.Option.Builder builder17 = builder14.argName("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder14.required();
        org.apache.commons.cli.Option.Builder builder20 = builder18.longOpt("hi!");
        org.apache.commons.cli.Option option21 = builder20.get();
        int int22 = option21.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup23 = new org.apache.commons.cli.OptionGroup();
        optionGroup23.setRequired(false);
        java.lang.String str26 = optionGroup23.getSelected();
        boolean boolean27 = optionGroup23.isRequired();
        boolean boolean28 = optionGroup23.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection29 = optionGroup23.getOptions();
        java.util.Collection<java.lang.String> strCollection30 = optionGroup23.getNames();
        boolean boolean31 = option21.equals((java.lang.Object) strCollection30);
        option21.setDescription("[]");
        boolean boolean34 = option21.isRequired();
        char char35 = option21.getValueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option21);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(option21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(optionCollection29);
        org.junit.Assert.assertNotNull(strCollection30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + char35 + "' != '" + '\000' + "'", char35 == '\000');
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0153");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        java.lang.String str16 = option9.toString();
        java.lang.String str17 = option9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str16, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0154");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(optionCollection8);
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0155");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0156");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        java.lang.Class<?> wildcardClass9 = builder5.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0157");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        java.lang.String str16 = option9.toString();
        option9.setRequired(false);
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str16, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0158");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.Option.Builder builder6 = builder0.longOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0159");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        boolean boolean7 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0160");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String[] strArray11 = option9.getValues();
        option9.setValueSeparator(' ');
        java.lang.Object obj14 = option9.getType();
        boolean boolean15 = option9.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(strArray11);
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0161");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.Object obj15 = option9.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = option9.addValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0162");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0163");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        boolean boolean15 = option9.hasValueSeparator();
        java.util.List<java.lang.String> strList16 = option9.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strList16);
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0164");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str14 = option9.getValue("hi!");
        boolean boolean15 = option9.hasArg();
        java.lang.String str16 = option9.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0165");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes1 = null;
        org.apache.commons.cli.Option.Builder builder2 = builder0.deprecated(deprecatedAttributes1);
        org.apache.commons.cli.Option.Builder builder3 = builder2.required();
        org.apache.commons.cli.Option.Builder builder5 = builder2.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0166");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("");
        org.apache.commons.cli.Option.Builder builder12 = builder11.valueSeparator();
        org.apache.commons.cli.Option.Builder builder14 = builder11.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder16 = builder14.valueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0167");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getOpt();
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.desc("[]");
        org.apache.commons.cli.Option.Builder builder25 = builder24.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder24.argName("[]");
        org.apache.commons.cli.Option.Builder builder28 = builder27.hasArg();
        org.apache.commons.cli.Option.Builder builder30 = builder27.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes31 = null;
        org.apache.commons.cli.Option.Builder builder32 = builder27.deprecated(deprecatedAttributes31);
        org.apache.commons.cli.Option.Builder builder33 = builder32.hasArg();
        org.apache.commons.cli.Option.Builder builder34 = builder33.required();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) builder33);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder34);
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0168");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "Option 'null''hi!': Deprecated", false, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0169");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder5.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0170");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("hi!");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes10 = null;
        org.apache.commons.cli.Option.Builder builder11 = builder9.deprecated(deprecatedAttributes10);
        org.apache.commons.cli.Option.Builder builder13 = builder11.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0171");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0172");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str14 = option9.getValue("hi!");
        boolean boolean15 = option9.hasArgs();
        java.lang.String str16 = option9.getOpt();
        java.lang.String str18 = option9.getValue((int) (short) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str18);
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0173");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        boolean boolean6 = optionGroup0.isSelected();
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0174");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String[] strArray11 = option9.getValues();
        option9.setValueSeparator(' ');
        java.lang.String str15 = option9.getValue(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(strArray11);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0175");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.argName("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder7.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0176");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.lang.String str8 = optionGroup0.getSelected();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0177");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str13 = option9.getKey();
        option9.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0178");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        boolean boolean12 = option9.acceptsArg();
        int int13 = option9.getArgs();
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0179");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection9 = optionGroup0.getNames();
        boolean boolean10 = optionGroup0.isSelected();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(strCollection9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0180");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option8 = builder7.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0181");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("hi!");
        org.apache.commons.cli.Option.Builder builder13 = builder11.hasArg(true);
        org.apache.commons.cli.Option.Builder builder15 = builder13.desc("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0182");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        int int14 = option9.getId();
        option9.setArgName("");
        java.lang.String str17 = option9.getLongOpt();
        java.util.List<java.lang.String> strList18 = option9.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertNotNull(strList18);
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0183");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.lang.String str5 = optionGroup0.getSelected();
        java.lang.String str6 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0184");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", true, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0185");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        boolean boolean15 = option9.hasValueSeparator();
        java.lang.String str17 = option9.getValue((int) (byte) -1);
        boolean boolean18 = option9.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0186");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder11.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.Class<?> wildcardClass16 = builder15.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0187");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.Class<?> wildcardClass15 = deprecatedAttributes14.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0188");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0189");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        option9.setArgName("[]");
        int int14 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0190");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.lang.String str4 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        org.apache.commons.cli.OptionGroup optionGroup15 = new org.apache.commons.cli.OptionGroup();
        boolean boolean16 = optionGroup15.isSelected();
        boolean boolean17 = optionGroup15.isSelected();
        boolean boolean18 = option14.equals((java.lang.Object) optionGroup15);
        boolean boolean19 = option14.hasArg();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option14);
        boolean boolean21 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0191");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getArgName();
        java.lang.String str22 = option9.toDeprecatedString();
        boolean boolean23 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str22, "Option 'null''hi!': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0192");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        boolean boolean4 = optionGroup0.isSelected();
        boolean boolean5 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0193");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", false, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0194");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        boolean boolean10 = optionGroup0.isSelected();
        java.lang.String str11 = optionGroup0.toString();
        java.util.Collection<java.lang.String> strCollection12 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strCollection12);
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0195");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        option9.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0196");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = option9.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0197");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        int int14 = option9.getId();
        java.lang.String str15 = option9.getOpt();
        java.lang.Class<?> wildcardClass16 = option9.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0198");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        boolean boolean14 = option9.requiresArg();
        boolean boolean15 = option9.hasArgs();
        java.lang.String str16 = option9.getArgName();
        boolean boolean17 = option9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0199");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        option9.setOptionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0200");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        option9.setLongOpt("[]");
        boolean boolean18 = option9.hasArg();
        char char19 = option9.getValueSeparator();
        boolean boolean20 = option9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0201");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0202");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder9.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0203");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.lang.String str10 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder11 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder13 = builder11.desc("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder13.deprecated();
        org.apache.commons.cli.Option.Builder builder16 = builder13.argName("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder13.required();
        org.apache.commons.cli.Option.Builder builder19 = builder17.longOpt("hi!");
        org.apache.commons.cli.Option option20 = builder19.get();
        boolean boolean21 = option20.acceptsArg();
        java.lang.String str23 = option20.getValue("");
        java.lang.String str24 = option20.toString();
        java.lang.String str25 = option20.getSince();
        java.lang.String str26 = option20.getValue();
        boolean boolean27 = option20.hasLongOpt();
        org.apache.commons.cli.OptionGroup optionGroup28 = optionGroup0.addOption(option20);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[]" + "'", str10, "[]");
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(option20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str24, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str25);
        org.junit.Assert.assertNull(str26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(optionGroup28);
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0204");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        boolean boolean9 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        java.lang.String str21 = option19.getArgName();
        option19.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.desc("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder26.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder26.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("hi!");
        org.apache.commons.cli.Option option33 = builder32.get();
        int int34 = option33.getArgs();
        java.lang.String[] strArray35 = option33.getValues();
        boolean boolean36 = option19.equals((java.lang.Object) strArray35);
        java.lang.String str37 = option19.toString();
        int int38 = option19.getId();
        org.apache.commons.cli.OptionGroup optionGroup39 = optionGroup0.addOption(option19);
        boolean boolean40 = optionGroup39.isRequired();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNull(strArray35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str37, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 104 + "'", int38 == 104);
        org.junit.Assert.assertNotNull(optionGroup39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0205");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        java.lang.Object obj13 = option9.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = option9.addValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0206");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder4 = builder0.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes5 = null;
        org.apache.commons.cli.Option.Builder builder6 = builder4.deprecated(deprecatedAttributes5);
        org.apache.commons.cli.Option.Builder builder8 = builder4.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder4.argName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder12 = builder4.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0207");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.requiresArg();
        java.lang.String str12 = option9.getValue((int) (short) 100);
        boolean boolean13 = option9.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0208");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.lang.String str8 = optionGroup0.getSelected();
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNull(str8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0209");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder2.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder8.longOpt("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0210");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str22 = option9.getValue("");
        java.lang.String str24 = option9.getValue((int) (byte) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNull(str24);
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0211");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        java.lang.Class<?> wildcardClass14 = option9.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0212");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        option9.setValueSeparator('4');
        option9.setArgs((int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option9.addValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0213");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", true, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0214");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection10 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(optionCollection10);
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0215");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.lang.String str10 = optionGroup0.toString();
        java.lang.String str11 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "[]" + "'", str10, "[]");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0216");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.desc("[]");
        org.apache.commons.cli.Option.Builder builder25 = builder24.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder24.argName("[]");
        org.apache.commons.cli.Option.Builder builder28 = builder27.hasArg();
        org.apache.commons.cli.Option.Builder builder30 = builder27.valueSeparator('4');
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) builder30);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0217");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder7.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0218");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        option9.setRequired(false);
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0219");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.longOpt("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0220");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        java.lang.Object obj14 = option9.clone();
        char char15 = option9.getValueSeparator();
        java.lang.Object obj16 = option9.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '#' + "'", char15 == '#');
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0221");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('#');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder10.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0222");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String[] strArray11 = option9.getValues();
        java.lang.String str12 = option9.getDescription();
        option9.setOptionalArg(true);
        boolean boolean15 = option9.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(strArray11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0223");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0224");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder10 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0225");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        java.lang.String str11 = optionGroup0.getSelected();
        boolean boolean12 = optionGroup0.isRequired();
        boolean boolean13 = optionGroup0.isSelected();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(strCollection10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0226");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = option9.addValue("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0227");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        boolean boolean14 = option9.requiresArg();
        boolean boolean15 = option9.hasArgs();
        org.apache.commons.cli.Option.Builder builder16 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder18 = builder16.desc("[]");
        org.apache.commons.cli.Option.Builder builder19 = builder18.deprecated();
        org.apache.commons.cli.Option.Builder builder21 = builder18.argName("[]");
        org.apache.commons.cli.Option.Builder builder22 = builder18.required();
        org.apache.commons.cli.Option.Builder builder24 = builder22.longOpt("hi!");
        org.apache.commons.cli.Option option25 = builder24.get();
        int int26 = option25.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup27 = new org.apache.commons.cli.OptionGroup();
        optionGroup27.setRequired(false);
        java.lang.String str30 = optionGroup27.getSelected();
        boolean boolean31 = optionGroup27.isRequired();
        boolean boolean32 = optionGroup27.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection33 = optionGroup27.getOptions();
        java.util.Collection<java.lang.String> strCollection34 = optionGroup27.getNames();
        boolean boolean35 = option25.equals((java.lang.Object) strCollection34);
        option25.setDescription("[]");
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class java.lang.Class (java.lang.String and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(option25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNull(str30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(optionCollection33);
        org.junit.Assert.assertNotNull(strCollection34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0228");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        boolean boolean30 = option9.hasOptionalArg();
        boolean boolean31 = option9.hasLongOpt();
        option9.setRequired(true);
        boolean boolean34 = option9.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0229");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0230");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        java.lang.String str18 = option9.getValue("");
        java.lang.String str20 = option9.getValue((int) (short) 10);
        java.lang.String str21 = option9.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
    }

    @Test
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0231");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0232");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.getArgName();
        int int15 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 104 + "'", int15 == 104);
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0233");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.setValueSeparator('a');
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0234");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        org.apache.commons.cli.OptionGroup optionGroup16 = new org.apache.commons.cli.OptionGroup();
        boolean boolean17 = optionGroup16.isSelected();
        boolean boolean18 = optionGroup16.isSelected();
        boolean boolean19 = option15.equals((java.lang.Object) optionGroup16);
        optionGroup0.setSelected(option15);
        java.lang.Class<?> wildcardClass21 = optionGroup0.getClass();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0235");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection8 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertNotNull(optionCollection8);
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0236");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder2.longOpt("hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder10 = builder8.option("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0237");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0238");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.Object obj15 = option9.getType();
        option9.setLongOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str19 = option9.getValue((int) (byte) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0239");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(optionCollection6);
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0240");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("[]");
        java.lang.String str13 = option9.getKey();
        int int14 = option9.getId();
        java.lang.String str15 = option9.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0241");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder3.required();
        org.apache.commons.cli.Option.Builder builder5 = builder3.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0242");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder0.numberOfArgs((int) (byte) 0);
        org.apache.commons.cli.Option.Builder builder9 = builder0.desc("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0243");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String[] strArray11 = option9.getValues();
        java.lang.String str12 = option9.getDescription();
        boolean boolean13 = option9.requiresArg();
        boolean boolean14 = option9.isRequired();
        java.lang.String str15 = option9.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(strArray11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0244");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.setValueSeparator('a');
        boolean boolean19 = option9.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0245");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        option9.setDescription("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0246");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        option9.clearValues();
        java.lang.String str15 = option9.getValue("hi!");
        java.lang.String str16 = option9.getSince();
        option9.setDescription("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0247");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0248");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        java.lang.String str13 = option12.toDeprecatedString();
        java.lang.String str14 = option12.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Option 'null''': Deprecated" + "'", str13, "Option 'null''': Deprecated");
        org.junit.Assert.assertNull(str14);
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0249");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0250");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        java.lang.String str30 = option9.getLongOpt();
        int int31 = option9.getArgs();
        option9.setDescription("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "hi!" + "'", str30, "hi!");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0251");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        boolean boolean14 = option9.requiresArg();
        option9.setDescription("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0252");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder4 = builder0.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option5 = builder0.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0253");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        boolean boolean8 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        java.lang.String str11 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0254");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder11.longOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0255");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.Class<?> wildcardClass9 = builder6.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0256");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "hi!", false, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0257");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder5.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0258");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder10.numberOfArgs((int) (byte) 10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0259");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0260");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        boolean boolean14 = option9.hasValueSeparator();
        java.lang.String str15 = option9.getKey();
        java.lang.Object obj16 = option9.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertNotNull(obj16);
        org.junit.Assert.assertEquals(obj16.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj16), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj16), "class java.lang.String");
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0261");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0262");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("hi!", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0263");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        boolean boolean21 = option9.hasArg();
        int int22 = option9.getId();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.argName("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder25.required();
        org.apache.commons.cli.Option.Builder builder31 = builder29.longOpt("hi!");
        org.apache.commons.cli.Option option32 = builder31.get();
        int int33 = option32.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup34 = new org.apache.commons.cli.OptionGroup();
        optionGroup34.setRequired(false);
        java.lang.String str37 = optionGroup34.getSelected();
        boolean boolean38 = optionGroup34.isRequired();
        boolean boolean39 = optionGroup34.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection40 = optionGroup34.getOptions();
        java.util.Collection<java.lang.String> strCollection41 = optionGroup34.getNames();
        boolean boolean42 = option32.equals((java.lang.Object) strCollection41);
        option32.setDescription("[]");
        option32.setDescription("hi!");
        boolean boolean47 = option32.hasArg();
        java.lang.String[] strArray48 = option32.getValues();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option32);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 104 + "'", int22 == 104);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertNull(str37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(optionCollection40);
        org.junit.Assert.assertNotNull(strCollection41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNull(strArray48);
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0264");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0265");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder5 = builder2.desc("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0266");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        java.lang.String str18 = option9.getValue("");
        java.lang.String str19 = option9.getDescription();
        boolean boolean20 = option9.isValuesEmpty();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0267");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        boolean boolean15 = optionGroup14.isSelected();
        boolean boolean16 = optionGroup14.isSelected();
        boolean boolean17 = option13.equals((java.lang.Object) optionGroup14);
        java.lang.String str18 = option13.getDescription();
        optionGroup0.setSelected(option13);
        option13.setRequired(true);
        int int22 = option13.getId();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter23 = option13.getConverter();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option13.getConverter();
        boolean boolean25 = option13.hasOptionalArg();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 104 + "'", int22 == 104);
        org.junit.Assert.assertNotNull(wildcardConverter23);
        org.junit.Assert.assertNotNull(wildcardConverter24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0268");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('a');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0269");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        boolean boolean15 = optionGroup14.isSelected();
        boolean boolean16 = optionGroup14.isSelected();
        boolean boolean17 = option13.equals((java.lang.Object) optionGroup14);
        java.lang.String str18 = option13.getDescription();
        optionGroup0.setSelected(option13);
        option13.setRequired(true);
        int int22 = option13.getId();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter23 = option13.getConverter();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option13.getConverter();
        boolean boolean25 = option13.acceptsArg();
        java.lang.String[] strArray26 = option13.getValues();
        java.lang.String str27 = option13.getDescription();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 104 + "'", int22 == 104);
        org.junit.Assert.assertNotNull(wildcardConverter23);
        org.junit.Assert.assertNotNull(wildcardConverter24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNull(strArray26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0270");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0271");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option6 = builder5.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0272");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        org.apache.commons.cli.OptionGroup optionGroup13 = new org.apache.commons.cli.OptionGroup();
        boolean boolean14 = option12.equals((java.lang.Object) optionGroup13);
        boolean boolean15 = optionGroup13.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0273");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        org.apache.commons.cli.Option.Builder builder9 = builder6.valueSeparator('4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder6.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0274");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder9.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder15 = builder9.valueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0275");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getArgName();
        java.lang.String str22 = option9.getDescription();
        boolean boolean23 = option9.isDeprecated();
        option9.setRequired(true);
        java.lang.Object obj26 = option9.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(obj26);
        org.junit.Assert.assertEquals(obj26.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj26), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj26), "class java.lang.String");
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0276");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder7 = builder5.option("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0277");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0278");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.String str15 = option9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0279");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0280");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.lang.String str5 = optionGroup0.toString();
        java.lang.String str6 = optionGroup0.getSelected();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
        org.junit.Assert.assertNull(str6);
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0281");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        boolean boolean15 = optionGroup14.isSelected();
        boolean boolean16 = optionGroup14.isSelected();
        boolean boolean17 = option13.equals((java.lang.Object) optionGroup14);
        java.lang.String str18 = option13.getDescription();
        optionGroup0.setSelected(option13);
        char char20 = option13.getValueSeparator();
        boolean boolean21 = option13.hasLongOpt();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0282");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str13 = option9.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[]" + "'", str13, "[]");
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0283");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str14 = option9.getValue("hi!");
        boolean boolean15 = option9.hasArgs();
        java.lang.String str16 = option9.getOpt();
        boolean boolean17 = option9.hasArgs();
        java.lang.String str18 = option9.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!" + "'", str18, "hi!");
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0284");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        java.lang.String str14 = option9.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str14, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0285");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("hi!");
        org.apache.commons.cli.Option.Builder builder12 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder14 = builder12.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes15 = null;
        org.apache.commons.cli.Option.Builder builder16 = builder14.deprecated(deprecatedAttributes15);
        org.apache.commons.cli.Option.Builder builder17 = builder16.hasArg();
        org.apache.commons.cli.Option.Builder builder18 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder20 = builder18.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder20.deprecated();
        org.apache.commons.cli.Option.Builder builder23 = builder20.argName("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder20.required();
        org.apache.commons.cli.Option.Builder builder26 = builder24.longOpt("hi!");
        org.apache.commons.cli.Option option27 = builder26.get();
        org.apache.commons.cli.OptionGroup optionGroup28 = new org.apache.commons.cli.OptionGroup();
        boolean boolean29 = optionGroup28.isSelected();
        boolean boolean30 = optionGroup28.isSelected();
        boolean boolean31 = option27.equals((java.lang.Object) optionGroup28);
        java.lang.String str32 = option27.getDescription();
        java.lang.String str34 = option27.getValue((int) 'a');
        option27.clearValues();
        option27.clearValues();
        java.lang.String str38 = option27.getValue((int) ' ');
        java.lang.String str39 = option27.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes40 = option27.getDeprecated();
        org.apache.commons.cli.Option.Builder builder41 = builder16.deprecated(deprecatedAttributes40);
        org.apache.commons.cli.Option.Builder builder42 = builder11.deprecated(deprecatedAttributes40);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(option27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[]" + "'", str32, "[]");
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNull(str39);
        org.junit.Assert.assertNotNull(deprecatedAttributes40);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder42);
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0286");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("[]");
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = option9.addValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0287");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder6.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = builder12.since("Option 'null''': Deprecated");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option15 = builder12.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0288");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        java.lang.Object obj13 = option9.clone();
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0289");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("");
        org.apache.commons.cli.Option.Builder builder14 = builder9.longOpt("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0290");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        int int14 = option9.getId();
        java.lang.String str15 = option9.getOpt();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0291");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        boolean boolean13 = option9.hasLongOpt();
        java.lang.String str14 = option9.getKey();
        java.lang.Object obj15 = option9.clone();
        java.lang.String str16 = option9.getLongOpt();
        boolean boolean17 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0292");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0293");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.requiresArg();
        boolean boolean11 = option9.isValuesEmpty();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0294");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder7.since("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0295");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str12 = option9.getOpt();
        java.lang.Object obj13 = option9.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(obj13);
        org.junit.Assert.assertEquals(obj13.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj13), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj13), "class java.lang.String");
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0296");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option5 = null;
        optionGroup0.setSelected(option5);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        org.junit.Assert.assertNotNull(optionCollection7);
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0297");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        java.lang.String str16 = option9.toString();
        option9.setOptionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str16, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0298");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder11.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder11.desc("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0299");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option9 = builder8.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0300");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str14, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0301");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str13 = option9.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Option 'null''hi!': Deprecated" + "'", str13, "Option 'null''hi!': Deprecated");
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0302");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        boolean boolean29 = option9.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0303");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", "", false, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0304");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder11 = builder8.valueSeparator('4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0305");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder4.required(false);
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder7.numberOfArgs((int) (short) 1);
        org.apache.commons.cli.Option.Builder builder14 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder15 = builder7.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0306");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        boolean boolean14 = option9.requiresArg();
        boolean boolean15 = option9.hasArgs();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes16 = option9.getDeprecated();
        java.lang.String str17 = option9.getArgName();
        boolean boolean18 = option9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0307");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.hasLongOpt();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder26.valueSeparator();
        org.apache.commons.cli.Option.Builder builder29 = builder27.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder30 = builder27.deprecated();
        org.apache.commons.cli.Option.Builder builder32 = builder27.longOpt("");
        boolean boolean33 = option9.equals((java.lang.Object) builder27);
        org.apache.commons.cli.Option.Builder builder34 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder36 = builder34.desc("[]");
        org.apache.commons.cli.Option.Builder builder37 = builder36.deprecated();
        org.apache.commons.cli.Option.Builder builder39 = builder36.argName("[]");
        org.apache.commons.cli.Option.Builder builder40 = builder36.required();
        org.apache.commons.cli.Option.Builder builder42 = builder36.longOpt("hi!");
        boolean boolean43 = option9.equals((java.lang.Object) builder36);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0308");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder8.required();
        org.apache.commons.cli.Option.Builder builder10 = builder8.required();
        org.apache.commons.cli.Option.Builder builder12 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder14 = builder12.optionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0309");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String[] strArray11 = option9.getValues();
        option9.setValueSeparator(' ');
        boolean boolean14 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(strArray11);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0310");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.desc("");
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder2.since("hi!");
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0311");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getArgName();
        java.lang.String str22 = option9.getDescription();
        boolean boolean23 = option9.isDeprecated();
        option9.setArgs(10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0312");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.isRequired();
        java.lang.String str23 = option9.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str23, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0313");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        java.lang.String str8 = optionGroup0.toString();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0314");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.lang.String str4 = optionGroup0.toString();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0315");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder11.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder17 = builder11.numberOfArgs((int) '4');
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder20 = builder19.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0316");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        option9.setValueSeparator(' ');
        boolean boolean13 = option9.hasLongOpt();
        boolean boolean14 = option9.isValuesEmpty();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0317");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder11.required(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0318");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String[] strArray25 = option23.getValues();
        boolean boolean26 = option9.equals((java.lang.Object) strArray25);
        java.util.List<java.lang.String> strList27 = option9.getValuesList();
        option9.setArgName("Option 'null''hi!': Deprecated");
        java.lang.String str30 = option9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean32 = option9.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strList27);
        org.junit.Assert.assertNull(str30);
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0319");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasOptionalArg();
        int int12 = option9.getArgs();
        boolean boolean13 = option9.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0320");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        option9.setValueSeparator('4');
        boolean boolean15 = option9.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0321");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        option9.setDescription("hi!");
        boolean boolean24 = option9.hasArg();
        org.apache.commons.cli.OptionGroup optionGroup25 = new org.apache.commons.cli.OptionGroup();
        optionGroup25.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection28 = optionGroup25.getOptions();
        java.lang.String str29 = optionGroup25.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection30 = optionGroup25.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection31 = optionGroup25.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) optionCollection31);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.util.LinkedHashMap$LinkedValues cannot be cast to class java.lang.Class (java.util.LinkedHashMap$LinkedValues and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(optionCollection28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[]" + "'", str29, "[]");
        org.junit.Assert.assertNotNull(optionCollection30);
        org.junit.Assert.assertNotNull(optionCollection31);
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0322");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        char char20 = option9.getValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + char20 + "' != '" + '\000' + "'", char20 == '\000');
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0323");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        boolean boolean30 = option9.hasOptionalArg();
        boolean boolean31 = option9.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0324");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        org.apache.commons.cli.OptionGroup optionGroup16 = new org.apache.commons.cli.OptionGroup();
        boolean boolean17 = optionGroup16.isSelected();
        boolean boolean18 = optionGroup16.isSelected();
        boolean boolean19 = option15.equals((java.lang.Object) optionGroup16);
        optionGroup0.setSelected(option15);
        boolean boolean21 = optionGroup0.isSelected();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0325");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option3 = null;
        optionGroup0.setSelected(option3);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        java.lang.String str20 = option18.getArgName();
        option18.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes23 = option18.getDeprecated();
        option18.setLongOpt("");
        option18.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        boolean boolean28 = option18.hasArg();
        optionGroup0.setSelected(option18);
        boolean boolean30 = option18.hasValueSeparator();
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes23);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0326");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.getSince();
        java.lang.String str15 = option9.getValue();
        java.lang.String str16 = option9.getDescription();
        java.lang.String str17 = option9.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0327");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        org.apache.commons.cli.OptionGroup optionGroup14 = new org.apache.commons.cli.OptionGroup();
        boolean boolean15 = optionGroup14.isSelected();
        boolean boolean16 = optionGroup14.isSelected();
        boolean boolean17 = option13.equals((java.lang.Object) optionGroup14);
        java.lang.String str18 = option13.getDescription();
        optionGroup0.setSelected(option13);
        option13.setRequired(true);
        boolean boolean22 = option13.hasArgs();
        boolean boolean23 = option13.hasArgName();
        boolean boolean24 = option13.hasArgs();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0328");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        java.lang.String[] strArray14 = option9.getValues();
        boolean boolean15 = option9.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertNull(strArray14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0329");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.getArgName();
        option9.setDescription("Option 'null''hi!': Deprecated");
        java.lang.Object obj17 = option9.clone();
        java.lang.String[] strArray18 = option9.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null hi! Deprecated :: Option 'null''hi!': Deprecated :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null hi! Deprecated :: Option 'null''hi!': Deprecated :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null hi! Deprecated :: Option 'null''hi!': Deprecated :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray18);
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0330");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder13 = builder11.option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0331");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("[--hi! []]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0332");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        boolean boolean30 = option9.hasOptionalArg();
        java.lang.String str31 = option9.getValue();
        boolean boolean32 = option9.hasLongOpt();
        boolean boolean33 = option9.hasOptionalArg();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0333");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        boolean boolean12 = option9.acceptsArg();
        boolean boolean13 = option9.isDeprecated();
        java.lang.String str14 = option9.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0334");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        java.lang.Object obj14 = option9.clone();
        char char15 = option9.getValueSeparator();
        java.lang.String str16 = option9.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals(obj14.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj14), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj14), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + char15 + "' != '" + '#' + "'", char15 == '#');
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi!" + "'", str16, "hi!");
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0335");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        java.util.List<java.lang.String> strList17 = option14.getValuesList();
        java.lang.String str18 = option14.getValue();
        boolean boolean19 = option14.requiresArg();
        optionGroup0.setSelected(option14);
        java.util.List<java.lang.String> strList21 = option14.getValuesList();
        boolean boolean22 = option14.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0336");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("[]");
        java.lang.String str13 = option9.getValue();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0337");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        java.util.List<java.lang.String> strList17 = option14.getValuesList();
        java.lang.String str18 = option14.getValue();
        boolean boolean19 = option14.requiresArg();
        optionGroup0.setSelected(option14);
        java.lang.String str21 = option14.getDescription();
        java.lang.String str22 = option14.getArgName();
        java.lang.String str23 = option14.getDescription();
        boolean boolean24 = option14.hasArgs();
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "[]" + "'", str23, "[]");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0338");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasOptionalArg();
        int int12 = option9.getArgs();
        boolean boolean13 = option9.hasArg();
        java.lang.String str14 = option9.getDescription();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0339");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder7 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder9 = builder7.desc("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder9.deprecated();
        org.apache.commons.cli.Option.Builder builder12 = builder9.argName("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder9.required();
        org.apache.commons.cli.Option.Builder builder15 = builder13.longOpt("hi!");
        org.apache.commons.cli.Option option16 = builder15.get();
        boolean boolean17 = option16.acceptsArg();
        java.lang.String str19 = option16.getValue("[]");
        java.lang.String str20 = option16.getKey();
        int int21 = option16.getId();
        org.apache.commons.cli.OptionGroup optionGroup22 = optionGroup0.addOption(option16);
        java.lang.String str23 = optionGroup22.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(option16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!" + "'", str20, "hi!");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 104 + "'", int21 == 104);
        org.junit.Assert.assertNotNull(optionGroup22);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0340");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.isRequired();
        char char23 = option9.getValueSeparator();
        java.lang.String str25 = option9.getValue("hi!");
        java.lang.String str26 = option9.toString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + char23 + "' != '" + '\000' + "'", char23 == '\000');
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "hi!" + "'", str25, "hi!");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str26, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0341");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getArgName();
        java.lang.String str22 = option9.getOpt();
        java.lang.Object obj23 = option9.clone();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter24 = option9.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNotNull(obj23);
        org.junit.Assert.assertEquals(obj23.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter24);
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0342");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder1 = org.apache.commons.cli.Option.builder("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0343");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        java.util.List<java.lang.String> strList17 = option14.getValuesList();
        java.lang.String str18 = option14.getValue();
        boolean boolean19 = option14.requiresArg();
        optionGroup0.setSelected(option14);
        boolean boolean21 = option14.isValuesEmpty();
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0344");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String[] strArray25 = option23.getValues();
        boolean boolean26 = option9.equals((java.lang.Object) strArray25);
        java.util.List<java.lang.String> strList27 = option9.getValuesList();
        boolean boolean28 = option9.hasArg();
        java.lang.String str29 = option9.getKey();
        int int30 = option9.getArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strList27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi!" + "'", str29, "hi!");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0345");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.lang.String str8 = optionGroup0.toString();
        optionGroup0.setRequired(true);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0346");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", "[ Option null hi! Deprecated :: [] :: class java.lang.String ]", false, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0347");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(true);
        boolean boolean9 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        java.lang.String str21 = option19.getArgName();
        option19.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder24 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder26 = builder24.desc("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder26.deprecated();
        org.apache.commons.cli.Option.Builder builder29 = builder26.argName("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder26.required();
        org.apache.commons.cli.Option.Builder builder32 = builder30.longOpt("hi!");
        org.apache.commons.cli.Option option33 = builder32.get();
        int int34 = option33.getArgs();
        java.lang.String[] strArray35 = option33.getValues();
        boolean boolean36 = option19.equals((java.lang.Object) strArray35);
        java.lang.String str37 = option19.toString();
        int int38 = option19.getId();
        org.apache.commons.cli.OptionGroup optionGroup39 = optionGroup0.addOption(option19);
        boolean boolean40 = option19.hasArgs();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(option33);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNull(strArray35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str37, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 104 + "'", int38 == 104);
        org.junit.Assert.assertNotNull(optionGroup39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0348");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder4.argName("");
        org.apache.commons.cli.Option.Builder builder8 = builder4.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder4.hasArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0349");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        java.lang.String str13 = option12.toDeprecatedString();
        boolean boolean14 = option12.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            int int15 = option12.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Option 'null''': Deprecated" + "'", str13, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0350");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option9.getDeprecated();
        java.lang.String str23 = option9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            int int24 = option9.getId();
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0351");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder7.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0352");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasOptionalArg();
        option9.setOptionalArg(true);
        java.lang.String str14 = option9.getKey();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi!" + "'", str14, "hi!");
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0353");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str20 = option9.getValue((int) ' ');
        java.lang.String str21 = option9.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option9.getDeprecated();
        option9.setRequired(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0354");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        java.lang.String[] strArray18 = option9.getValues();
        java.lang.String[] strArray19 = option9.getValues();
        java.lang.Object obj20 = option9.clone();
        java.lang.String[] strArray21 = option9.getValues();
        option9.setValueSeparator(' ');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(strArray18);
        org.junit.Assert.assertNull(strArray19);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray21);
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0355");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        boolean boolean30 = option9.hasOptionalArg();
        java.lang.String str31 = option9.getValue();
        boolean boolean32 = option9.hasLongOpt();
        boolean boolean33 = option9.hasOptionalArg();
        java.lang.Object obj34 = option9.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNull(str31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(obj34);
        org.junit.Assert.assertEquals(obj34.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj34), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj34), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0356");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.getSince();
        java.lang.String str15 = option9.getValue();
        java.lang.String str16 = option9.getDescription();
        java.lang.String[] strArray17 = option9.getValues();
        java.lang.String str19 = option9.getValue(100);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertNull(str15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNull(strArray17);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0357");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option13 = builder10.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0358");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        org.apache.commons.cli.OptionGroup optionGroup16 = new org.apache.commons.cli.OptionGroup();
        boolean boolean17 = optionGroup16.isSelected();
        boolean boolean18 = optionGroup16.isSelected();
        boolean boolean19 = option15.equals((java.lang.Object) optionGroup16);
        optionGroup0.setSelected(option15);
        boolean boolean21 = option15.acceptsArg();
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0359");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        boolean boolean21 = option9.hasArg();
        java.lang.String str22 = option9.getKey();
        java.lang.String str23 = option9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0360");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        java.lang.String str9 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "[]" + "'", str9, "[]");
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0361");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.Object obj15 = option9.clone();
        java.lang.Object obj16 = null;
        option9.setType(obj16);
        org.apache.commons.cli.Converter<?, ?> wildcardConverter18 = option9.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardConverter18);
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0362");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder9 = builder7.numberOfArgs((int) '4');
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder10.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0363");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        org.apache.commons.cli.Option option7 = null;
        optionGroup0.setSelected(option7);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        java.lang.String str11 = optionGroup0.getSelected();
        boolean boolean12 = optionGroup0.isRequired();
        boolean boolean13 = optionGroup0.isRequired();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(strCollection10);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0364");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0365");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        option9.setLongOpt("[]");
        boolean boolean18 = option9.hasArg();
        char char19 = option9.getValueSeparator();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes20 = option9.getDeprecated();
        java.lang.String str22 = option9.getValue("hi!");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
        org.junit.Assert.assertNotNull(deprecatedAttributes20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0366");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        option9.clearValues();
        java.lang.String str15 = option9.getValue("hi!");
        char char16 = option9.getValueSeparator();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder17.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = null;
        org.apache.commons.cli.Option.Builder builder23 = builder21.deprecated(deprecatedAttributes22);
        org.apache.commons.cli.Option.Builder builder25 = builder21.longOpt("[]");
        boolean boolean26 = option9.equals((java.lang.Object) builder21);
        option9.setArgs((int) (short) -1);
        option9.setRequired(true);
        boolean boolean31 = option9.isRequired();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0367");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder10 = builder4.hasArgs();
        org.apache.commons.cli.Option.Builder builder12 = builder10.hasArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0368");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        java.lang.String str22 = option9.toDeprecatedString();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Option 'null''': Deprecated" + "'", str22, "Option 'null''': Deprecated");
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0369");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String str29 = option9.getArgName();
        boolean boolean30 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "[]" + "'", str29, "[]");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0370");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder4 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder6 = builder4.desc("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder6.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder6.argName("[]");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder12 = builder10.longOpt("hi!");
        org.apache.commons.cli.Option option13 = builder12.get();
        int int14 = option13.getArgs();
        boolean boolean15 = option13.hasValueSeparator();
        java.lang.String str17 = option13.getValue("hi!");
        int int18 = option13.getId();
        option13.setArgName("");
        optionGroup0.setSelected(option13);
        option13.setArgs((int) (short) 1);
        char char24 = option13.getValueSeparator();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
        org.junit.Assert.assertTrue("'" + char24 + "' != '" + '\000' + "'", char24 == '\000');
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0371");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArgs();
        java.lang.Class<?> wildcardClass7 = builder2.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0372");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.Object obj15 = option9.getType();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "class java.lang.String");
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0373");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.String str16 = option9.getValue(0);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = option9.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0374");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        option9.setRequired(false);
        java.lang.String str16 = option9.getSince();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0375");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.desc("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder23.deprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder23.argName("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder23.required();
        org.apache.commons.cli.Option.Builder builder29 = builder27.longOpt("hi!");
        org.apache.commons.cli.Option option30 = builder29.get();
        int int31 = option30.getArgs();
        java.lang.String str32 = option30.getArgName();
        java.util.List<java.lang.String> strList33 = option30.getValuesList();
        java.lang.String str34 = option30.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes35 = option30.getDeprecated();
        boolean boolean36 = option30.hasOptionalArg();
        boolean boolean37 = option30.hasValueSeparator();
        java.lang.String str38 = option30.getSince();
        java.lang.Object obj39 = option30.clone();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) option30);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option cannot be cast to class java.lang.Class (org.apache.commons.cli.Option is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(option30);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[]" + "'", str32, "[]");
        org.junit.Assert.assertNotNull(strList33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(deprecatedAttributes35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(obj39);
        org.junit.Assert.assertEquals(obj39.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj39), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj39), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0376");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isSelected();
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0377");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.lang.String str5 = optionGroup0.getSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        boolean boolean8 = optionGroup0.isSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection9 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection10 = optionGroup0.getOptions();
        boolean boolean11 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(optionCollection9);
        org.junit.Assert.assertNotNull(optionCollection10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0378");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.isDeprecated();
        boolean boolean16 = option9.hasLongOpt();
        java.lang.Object obj17 = option9.clone();
        java.lang.Class<?> wildcardClass18 = option9.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0379");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        option9.setLongOpt("[]");
        boolean boolean18 = option9.hasArg();
        char char19 = option9.getValueSeparator();
        java.lang.String str20 = option9.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + char19 + "' != '" + '\000' + "'", char19 == '\000');
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "[]" + "'", str20, "[]");
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0380");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        java.lang.Object obj20 = option9.clone();
        boolean boolean21 = option9.isRequired();
        java.lang.String str22 = option9.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi!" + "'", str22, "hi!");
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0381");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.required(false);
        org.apache.commons.cli.Option.Builder builder6 = builder2.hasArgs();
        org.apache.commons.cli.Option.Builder builder7 = builder6.required();
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder10.argName("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder10.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("hi!");
        org.apache.commons.cli.Option option17 = builder16.get();
        org.apache.commons.cli.OptionGroup optionGroup18 = new org.apache.commons.cli.OptionGroup();
        boolean boolean19 = optionGroup18.isSelected();
        boolean boolean20 = optionGroup18.isSelected();
        boolean boolean21 = option17.equals((java.lang.Object) optionGroup18);
        java.lang.String str22 = option17.getDescription();
        java.lang.String str24 = option17.getValue((int) 'a');
        option17.clearValues();
        option17.clearValues();
        java.lang.String str28 = option17.getValue((int) ' ');
        java.lang.String str29 = option17.getOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes30 = option17.getDeprecated();
        org.apache.commons.cli.Option.Builder builder31 = builder7.deprecated(deprecatedAttributes30);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "[]" + "'", str22, "[]");
        org.junit.Assert.assertNull(str24);
        org.junit.Assert.assertNull(str28);
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertNotNull(deprecatedAttributes30);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0382");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = option9.addValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0383");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        java.lang.String str18 = option9.getValue("");
        java.lang.String str19 = option9.getDescription();
        java.lang.Object obj20 = option9.getType();
        boolean boolean21 = option9.isRequired();
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertNotNull(obj20);
        org.junit.Assert.assertEquals(obj20.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj20), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj20), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0384");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        int int14 = option9.getId();
        option9.setArgName("");
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder19.deprecated();
        org.apache.commons.cli.Option.Builder builder22 = builder19.argName("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder19.required();
        org.apache.commons.cli.Option.Builder builder25 = builder23.longOpt("hi!");
        org.apache.commons.cli.Option option26 = builder25.get();
        org.apache.commons.cli.OptionGroup optionGroup27 = new org.apache.commons.cli.OptionGroup();
        boolean boolean28 = optionGroup27.isSelected();
        boolean boolean29 = optionGroup27.isSelected();
        boolean boolean30 = option26.equals((java.lang.Object) optionGroup27);
        java.lang.String str31 = option26.getDescription();
        java.lang.String str33 = option26.getValue((int) 'a');
        java.lang.String str35 = option26.getValue("");
        java.lang.String str36 = option26.getDescription();
        java.lang.Object obj37 = option26.getType();
        boolean boolean38 = option9.equals(obj37);
        java.lang.String str39 = option9.getLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(option26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "[]" + "'", str36, "[]");
        org.junit.Assert.assertNotNull(obj37);
        org.junit.Assert.assertEquals(obj37.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj37), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj37), "class java.lang.String");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "hi!" + "'", str39, "hi!");
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0385");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        java.lang.String str21 = option9.getValue(104);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = option9.addValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0386");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection10 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(strCollection10);
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0387");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        java.lang.String str21 = option9.getOpt();
        option9.setDescription("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNull(str21);
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0388");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        option9.clearValues();
        java.lang.String str15 = option9.getValue("hi!");
        char char16 = option9.getValueSeparator();
        org.apache.commons.cli.Option.Builder builder17 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder19 = builder17.desc("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder17.desc("");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = null;
        org.apache.commons.cli.Option.Builder builder23 = builder21.deprecated(deprecatedAttributes22);
        org.apache.commons.cli.Option.Builder builder25 = builder21.longOpt("[]");
        boolean boolean26 = option9.equals((java.lang.Object) builder21);
        option9.setArgs((int) (short) -1);
        boolean boolean29 = option9.hasLongOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertTrue("'" + char16 + "' != '" + '\000' + "'", char16 == '\000');
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0389");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder8 = builder2.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0390");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.lang.String str4 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        option14.setValueSeparator('#');
        java.lang.Object obj19 = option14.clone();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option14);
        org.apache.commons.cli.Option.Builder builder21 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder23 = builder21.desc("[]");
        org.apache.commons.cli.Option.Builder builder24 = builder23.deprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder23.argName("[]");
        org.apache.commons.cli.Option.Builder builder27 = builder23.required();
        org.apache.commons.cli.Option.Builder builder29 = builder27.longOpt("hi!");
        org.apache.commons.cli.Option option30 = builder29.get();
        int int31 = option30.getArgs();
        java.lang.String str32 = option30.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes33 = option30.getDeprecated();
        java.lang.String str34 = option30.getSince();
        org.apache.commons.cli.OptionGroup optionGroup35 = optionGroup20.addOption(option30);
        java.lang.String str36 = option30.getKey();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(option30);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "[]" + "'", str32, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes33);
        org.junit.Assert.assertNull(str34);
        org.junit.Assert.assertNotNull(optionGroup35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "hi!" + "'", str36, "hi!");
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0391");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[]", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0392");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0393");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder8.valueSeparator();
        org.apache.commons.cli.Option.Builder builder10 = builder8.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0394");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        option9.setRequired(false);
        boolean boolean16 = option9.isValuesEmpty();
        boolean boolean17 = option9.requiresArg();
        org.apache.commons.cli.OptionGroup optionGroup18 = new org.apache.commons.cli.OptionGroup();
        optionGroup18.setRequired(false);
        optionGroup18.setRequired(true);
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.argName("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder25.required();
        org.apache.commons.cli.Option.Builder builder31 = builder29.longOpt("hi!");
        org.apache.commons.cli.Option option32 = builder31.get();
        int int33 = option32.getArgs();
        java.lang.String str34 = option32.getArgName();
        java.util.List<java.lang.String> strList35 = option32.getValuesList();
        java.lang.String str36 = option32.getValue();
        boolean boolean37 = option32.requiresArg();
        optionGroup18.setSelected(option32);
        java.lang.String str39 = option32.getDescription();
        boolean boolean40 = option32.isRequired();
        option32.setValueSeparator(' ');
        boolean boolean43 = option9.equals((java.lang.Object) ' ');
        org.apache.commons.cli.Option.Builder builder44 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder46 = builder44.desc("[]");
        org.apache.commons.cli.Option.Builder builder47 = builder46.deprecated();
        org.apache.commons.cli.Option.Builder builder49 = builder46.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder50 = builder49.deprecated();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) builder49);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(option32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + (-1) + "'", int33 == (-1));
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "[]" + "'", str34, "[]");
        org.junit.Assert.assertNotNull(strList35);
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "[]" + "'", str39, "[]");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder50);
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0395");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder7.longOpt("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder10 = builder9.hasArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0396");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder10.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = builder13.hasArg();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0397");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArgs();
        org.apache.commons.cli.Option.Builder builder5 = builder0.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("Option 'null''': Deprecated");
        org.apache.commons.cli.Option.Builder builder9 = builder7.required(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0398");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder0.hasArg();
        java.lang.Class<?> wildcardClass4 = builder3.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0399");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.optionalArg(false);
        org.apache.commons.cli.Option.Builder builder8 = builder5.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder8.since("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder12 = builder8.option("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0400");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        boolean boolean22 = option9.hasValueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0401");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        java.lang.Object obj17 = option9.getType();
        java.lang.String[] strArray18 = option9.getValues();
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
        org.junit.Assert.assertNull(strArray18);
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0402");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder10 = builder6.required();
        org.apache.commons.cli.Option.Builder builder11 = builder6.valueSeparator();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0403");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("[]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0404");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        java.lang.Object obj21 = option9.clone();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = option9.addValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(obj21);
        org.junit.Assert.assertEquals(obj21.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj21), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0405");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((-1));
        org.apache.commons.cli.Option.Builder builder12 = builder8.hasArg(true);
        org.apache.commons.cli.Option option13 = builder8.build();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(option13);
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0406");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.hasLongOpt();
        boolean boolean23 = option9.isValuesEmpty();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes24 = option9.getDeprecated();
        java.lang.String[] strArray25 = option9.getValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes24);
        org.junit.Assert.assertNull(strArray25);
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0407");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.lang.String str6 = optionGroup0.toString();
        boolean boolean7 = optionGroup0.isSelected();
        boolean boolean8 = optionGroup0.isSelected();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        optionGroup20.setRequired(false);
        java.lang.String str23 = optionGroup20.getSelected();
        boolean boolean24 = optionGroup20.isRequired();
        boolean boolean25 = optionGroup20.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup20.getOptions();
        java.util.Collection<java.lang.String> strCollection27 = optionGroup20.getNames();
        boolean boolean28 = option18.equals((java.lang.Object) strCollection27);
        option18.setDescription("[]");
        boolean boolean31 = option18.hasLongOpt();
        optionGroup0.setSelected(option18);
        java.lang.String str33 = option18.getSince();
        option18.clearValues();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNotNull(strCollection27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNull(str33);
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0408");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("hi!", "Option 'null''hi!': Deprecated", false, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0409");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("", "[]", false, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Empty option name.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0410");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.setValueSeparator('a');
        org.apache.commons.cli.OptionGroup optionGroup19 = new org.apache.commons.cli.OptionGroup();
        optionGroup19.setRequired(false);
        java.lang.String str22 = optionGroup19.getSelected();
        boolean boolean23 = optionGroup19.isRequired();
        boolean boolean24 = optionGroup19.isSelected();
        boolean boolean25 = optionGroup19.isRequired();
        java.util.Collection<java.lang.String> strCollection26 = optionGroup19.getNames();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) optionGroup19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.OptionGroup cannot be cast to class java.lang.Class (org.apache.commons.cli.OptionGroup is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(strCollection26);
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0411");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str12 = option9.getOpt();
        java.util.List<java.lang.String> strList13 = option9.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(str12);
        org.junit.Assert.assertNotNull(strList13);
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0412");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.isDeprecated();
        boolean boolean16 = option9.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes17 = option9.getDeprecated();
        boolean boolean18 = option9.requiresArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0413");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str19 = option9.getOpt();
        option9.setArgName("[--hi! []]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str19);
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0414");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection6 = optionGroup0.getOptions();
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        optionGroup20.setRequired(false);
        java.lang.String str23 = optionGroup20.getSelected();
        boolean boolean24 = optionGroup20.isRequired();
        boolean boolean25 = optionGroup20.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup20.getOptions();
        java.util.Collection<java.lang.String> strCollection27 = optionGroup20.getNames();
        boolean boolean28 = option18.equals((java.lang.Object) strCollection27);
        option18.setDescription("[]");
        boolean boolean31 = option18.isRequired();
        optionGroup0.setSelected(option18);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(optionCollection6);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNotNull(strCollection27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0415");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        option9.setLongOpt("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0416");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.valueSeparator(' ');
        org.apache.commons.cli.Option.Builder builder11 = builder10.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0417");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--hi! []]", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0418");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.longOpt("[--hi! []]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0419");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0420");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        boolean boolean20 = option9.isDeprecated();
        option9.setValueSeparator('4');
        org.apache.commons.cli.OptionGroup optionGroup23 = new org.apache.commons.cli.OptionGroup();
        optionGroup23.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup23.getOptions();
        java.lang.String str27 = optionGroup23.toString();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection28 = optionGroup23.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection29 = optionGroup23.getOptions();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) optionCollection29);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.util.LinkedHashMap$LinkedValues cannot be cast to class java.lang.Class (java.util.LinkedHashMap$LinkedValues and java.lang.Class are in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[]" + "'", str27, "[]");
        org.junit.Assert.assertNotNull(optionCollection28);
        org.junit.Assert.assertNotNull(optionCollection29);
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0421");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        option9.setValueSeparator('4');
        java.lang.String str16 = option9.getValue("Option 'null''': Deprecated");
        boolean boolean17 = option9.hasOptionalArg();
        int int18 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Option 'null''': Deprecated" + "'", str16, "Option 'null''': Deprecated");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 104 + "'", int18 == 104);
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0422");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("hi!", "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'hi!' contains an illegal character : '!'.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0423");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator('4');
        org.apache.commons.cli.Option.Builder builder11 = builder7.numberOfArgs((int) (byte) 1);
        org.apache.commons.cli.Option.Builder builder13 = builder11.numberOfArgs(104);
        org.apache.commons.cli.Option.Builder builder14 = builder11.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0424");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''': Deprecated", true, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0425");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder4.longOpt("");
        org.apache.commons.cli.Option.Builder builder11 = builder4.hasArg(true);
        org.apache.commons.cli.Option option12 = builder11.get();
        boolean boolean13 = option12.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(option12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0426");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        boolean boolean12 = option9.acceptsArg();
        int int13 = option9.getArgs();
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        boolean boolean16 = option9.isRequired();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0427");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[]", "Option 'null''hi!': Deprecated", false, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0428");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        option9.setLongOpt("[]");
        java.lang.String str18 = option9.getDescription();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "[]" + "'", str18, "[]");
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0429");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        option9.setArgs((-1));
        java.lang.String str15 = option9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str15);
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0430");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.since("");
        org.apache.commons.cli.Option.Builder builder9 = builder5.hasArgs();
        org.apache.commons.cli.Option.Builder builder10 = builder5.required();
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArgs();
        org.apache.commons.cli.Option.Builder builder13 = builder11.argName("");
        org.apache.commons.cli.Option.Builder builder15 = builder11.desc("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.apache.commons.cli.Option.Builder builder17 = builder11.numberOfArgs((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option18 = builder17.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0431");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        java.lang.String str13 = option9.toString();
        boolean boolean14 = option9.hasOptionalArg();
        option9.setOptionalArg(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0432");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder15.hasArg();
        org.apache.commons.cli.Option.Builder builder18 = builder15.since("");
        org.apache.commons.cli.Option.Builder builder19 = builder15.hasArgs();
        boolean boolean20 = option9.equals((java.lang.Object) builder19);
        boolean boolean21 = option9.hasOptionalArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0433");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        boolean boolean12 = option9.acceptsArg();
        int int13 = option9.getArgs();
        option9.setArgs((int) '#');
        boolean boolean16 = option9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0434");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String[] strArray25 = option23.getValues();
        boolean boolean26 = option9.equals((java.lang.Object) strArray25);
        java.lang.String str27 = option9.toString();
        int int28 = option9.getId();
        boolean boolean29 = option9.hasArgs();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str27, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 104 + "'", int28 == 104);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0435");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        java.lang.String str17 = option9.getSince();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0436");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        boolean boolean12 = option9.hasOptionalArg();
        java.lang.String str13 = option9.getSince();
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0437");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.String str16 = option9.getValue(0);
        java.lang.Object obj17 = option9.getType();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = option9.addValue("[--hi! []]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "class java.lang.String");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "class java.lang.String");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "class java.lang.String");
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0438");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder9.since("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder9.hasArg();
        org.apache.commons.cli.Option.Builder builder14 = builder12.required(true);
        org.apache.commons.cli.Option.Builder builder15 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder17 = builder15.desc("[]");
        org.apache.commons.cli.Option.Builder builder18 = builder17.deprecated();
        org.apache.commons.cli.Option.Builder builder20 = builder17.argName("[]");
        org.apache.commons.cli.Option.Builder builder21 = builder17.required();
        org.apache.commons.cli.Option.Builder builder23 = builder21.longOpt("hi!");
        org.apache.commons.cli.Option option24 = builder23.get();
        int int25 = option24.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup26 = new org.apache.commons.cli.OptionGroup();
        optionGroup26.setRequired(false);
        java.lang.String str29 = optionGroup26.getSelected();
        boolean boolean30 = optionGroup26.isRequired();
        boolean boolean31 = optionGroup26.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection32 = optionGroup26.getOptions();
        java.util.Collection<java.lang.String> strCollection33 = optionGroup26.getNames();
        boolean boolean34 = option24.equals((java.lang.Object) strCollection33);
        option24.setDescription("[]");
        boolean boolean37 = option24.hasLongOpt();
        boolean boolean38 = option24.isValuesEmpty();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes39 = option24.getDeprecated();
        org.apache.commons.cli.Option.Builder builder40 = builder14.deprecated(deprecatedAttributes39);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(option24);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNull(str29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(optionCollection32);
        org.junit.Assert.assertNotNull(strCollection33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes39);
        org.junit.Assert.assertNotNull(builder40);
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0439");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder9.valueSeparator();
        org.apache.commons.cli.Option.Builder builder12 = builder10.optionalArg(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0440");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        java.lang.String str21 = option19.getArgName();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option19.getDeprecated();
        java.lang.Object obj23 = option19.clone();
        option19.setArgName("Option 'null''hi!': Deprecated");
        org.apache.commons.cli.OptionGroup optionGroup26 = optionGroup0.addOption(option19);
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
        org.junit.Assert.assertNotNull(obj23);
        org.junit.Assert.assertEquals(obj23.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj23), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionGroup26);
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0441");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        java.lang.String str6 = optionGroup0.toString();
        java.lang.String str7 = optionGroup0.getSelected();
        java.lang.String str8 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup20 = new org.apache.commons.cli.OptionGroup();
        optionGroup20.setRequired(false);
        java.lang.String str23 = optionGroup20.getSelected();
        boolean boolean24 = optionGroup20.isRequired();
        boolean boolean25 = optionGroup20.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection26 = optionGroup20.getOptions();
        java.util.Collection<java.lang.String> strCollection27 = optionGroup20.getNames();
        boolean boolean28 = option18.equals((java.lang.Object) strCollection27);
        java.lang.Object obj29 = option18.clone();
        boolean boolean30 = option18.isRequired();
        java.lang.String str31 = option18.getDescription();
        org.apache.commons.cli.OptionGroup optionGroup32 = optionGroup0.addOption(option18);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "[]" + "'", str6, "[]");
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(optionCollection26);
        org.junit.Assert.assertNotNull(strCollection27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(obj29);
        org.junit.Assert.assertEquals(obj29.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj29), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj29), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertNotNull(optionGroup32);
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0442");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        java.util.List<java.lang.String> strList17 = option14.getValuesList();
        java.lang.String str18 = option14.getValue();
        boolean boolean19 = option14.requiresArg();
        optionGroup0.setSelected(option14);
        java.lang.String str21 = option14.getDescription();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes22 = option14.getDeprecated();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder30 = builder25.desc("");
        org.apache.commons.cli.Option.Builder builder31 = builder25.hasArg();
        boolean boolean32 = option14.equals((java.lang.Object) builder31);
        org.apache.commons.cli.Option.Builder builder33 = builder31.hasArg();
        org.apache.commons.cli.Option.Builder builder35 = builder33.hasArg(false);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0443");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.lang.String str12 = option9.getDescription();
        java.lang.String str13 = option9.getKey();
        java.lang.String str14 = option9.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "[]" + "'", str12, "[]");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0444");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String[] strArray25 = option23.getValues();
        boolean boolean26 = option9.equals((java.lang.Object) strArray25);
        java.util.List<java.lang.String> strList27 = option9.getValuesList();
        boolean boolean28 = option9.hasArg();
        boolean boolean29 = option9.hasOptionalArg();
        boolean boolean30 = option9.isValuesEmpty();
        option9.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strList27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0445");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter16 = option9.getConverter();
        java.lang.String str17 = option9.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(wildcardConverter16);
        org.junit.Assert.assertNull(str17);
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0446");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        java.lang.String str14 = option9.getArgName();
        option9.setDescription("Option 'null''hi!': Deprecated");
        boolean boolean17 = option9.hasArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0447");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        boolean boolean11 = option9.hasValueSeparator();
        java.lang.String str13 = option9.getValue("hi!");
        int int14 = option9.getId();
        option9.setArgName("");
        java.lang.Object obj17 = option9.clone();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi!" + "'", str13, "hi!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 104 + "'", int14 == 104);
        org.junit.Assert.assertNotNull(obj17);
        org.junit.Assert.assertEquals(obj17.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj17), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0448");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getLongOpt();
        boolean boolean12 = option9.hasOptionalArg();
        boolean boolean13 = option9.hasArgs();
        boolean boolean14 = option9.acceptsArg();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0449");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection5 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        boolean boolean16 = option15.acceptsArg();
        java.lang.String str18 = option15.getValue("");
        java.lang.String str19 = option15.toString();
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder20.desc("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder22.argName("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder22.required();
        org.apache.commons.cli.Option.Builder builder28 = builder26.longOpt("hi!");
        org.apache.commons.cli.Option option29 = builder28.get();
        int int30 = option29.getArgs();
        java.lang.String str31 = option29.getArgName();
        java.util.List<java.lang.String> strList32 = option29.getValuesList();
        java.lang.String str33 = option29.getValue();
        option15.setType((java.lang.Object) str33);
        java.lang.String[] strArray35 = option15.getValues();
        java.lang.String str36 = option15.getLongOpt();
        int int37 = option15.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup38 = optionGroup0.addOption(option15);
        boolean boolean39 = option15.isDeprecated();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertNotNull(strCollection5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str19, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "[]" + "'", str31, "[]");
        org.junit.Assert.assertNotNull(strList32);
        org.junit.Assert.assertNull(str33);
        org.junit.Assert.assertNull(strArray35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "hi!" + "'", str36, "hi!");
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(optionGroup38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0450");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        option9.setRequired(true);
        option9.setArgs(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0451");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        boolean boolean3 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection4 = optionGroup0.getNames();
        java.lang.String str5 = optionGroup0.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strCollection4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "[]" + "'", str5, "[]");
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0452");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        boolean boolean14 = option9.isDeprecated();
        java.lang.String str16 = option9.getValue((int) (byte) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0453");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder8 = builder5.hasArg(true);
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes9 = null;
        org.apache.commons.cli.Option.Builder builder10 = builder5.deprecated(deprecatedAttributes9);
        org.apache.commons.cli.Option.Builder builder11 = builder10.hasArg();
        org.apache.commons.cli.Option.Builder builder12 = builder11.required();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder14 = builder11.option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0454");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.hasLongOpt();
        boolean boolean23 = option9.isValuesEmpty();
        option9.setDescription("Option 'null''': Deprecated");
        option9.clearValues();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0455");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        java.lang.String str12 = option9.getValue("");
        java.lang.String str13 = option9.toString();
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String str25 = option23.getArgName();
        java.util.List<java.lang.String> strList26 = option23.getValuesList();
        java.lang.String str27 = option23.getValue();
        option9.setType((java.lang.Object) str27);
        java.lang.String[] strArray29 = option9.getValues();
        boolean boolean30 = option9.hasOptionalArg();
        boolean boolean31 = option9.hasLongOpt();
        java.lang.String[] strArray32 = option9.getValues();
        org.apache.commons.cli.Converter<?, ?> wildcardConverter33 = option9.getConverter();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str13, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "[]" + "'", str25, "[]");
        org.junit.Assert.assertNotNull(strList26);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNull(strArray29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNull(strArray32);
        org.junit.Assert.assertNotNull(wildcardConverter33);
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0456");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder10 = builder8.hasArg(false);
        org.apache.commons.cli.Option.Builder builder12 = builder8.argName("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0457");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        org.apache.commons.cli.Option option6 = null;
        optionGroup0.setSelected(option6);
        org.apache.commons.cli.Option option8 = null;
        optionGroup0.setSelected(option8);
        java.lang.String str10 = optionGroup0.getSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0458");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("[--hi! []]", "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0459");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder4 = builder3.valueSeparator();
        org.apache.commons.cli.Option.Builder builder6 = builder4.optionalArg(true);
        org.apache.commons.cli.Option.Builder builder7 = builder6.valueSeparator();
        org.apache.commons.cli.Option.Builder builder9 = builder6.since("");
        org.apache.commons.cli.Option.Builder builder11 = builder9.required(false);
        org.apache.commons.cli.Option.Builder builder13 = builder11.hasArg(false);
        org.apache.commons.cli.Option.Builder builder15 = builder13.since("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0460");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "Option 'null''': Deprecated", false, "Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0461");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        option9.setLongOpt("[]");
        boolean boolean18 = option9.hasArg();
        java.lang.Class<?> wildcardClass19 = option9.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0462");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", true, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0463");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", "Option 'null''': Deprecated", true, "[]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0464");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder7.valueSeparator('a');
        org.apache.commons.cli.Option.Builder builder13 = builder7.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder7.required(false);
        org.apache.commons.cli.Option.Builder builder17 = builder7.numberOfArgs((int) '4');
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0465");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder9 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder10 = builder5.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option11 = builder10.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0466");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.lang.String str4 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        option14.setValueSeparator('#');
        java.lang.Object obj19 = option14.clone();
        org.apache.commons.cli.OptionGroup optionGroup20 = optionGroup0.addOption(option14);
        option14.setValueSeparator('4');
        boolean boolean23 = option14.hasValueSeparator();
        java.util.List<java.lang.String> strList24 = option14.getValuesList();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(obj19);
        org.junit.Assert.assertEquals(obj19.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj19), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj19), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(optionGroup20);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(strList24);
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0467");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        boolean boolean22 = option9.hasLongOpt();
        org.apache.commons.cli.Option.Builder builder23 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder25 = builder23.desc("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder25.deprecated();
        org.apache.commons.cli.Option.Builder builder28 = builder25.argName("[]");
        org.apache.commons.cli.Option.Builder builder29 = builder28.hasArg();
        org.apache.commons.cli.Option.Builder builder30 = builder28.required();
        org.apache.commons.cli.Option.Builder builder32 = builder28.required(true);
        org.apache.commons.cli.Option.Builder builder34 = builder32.since("hi!");
        org.apache.commons.cli.Option.Builder builder36 = builder34.hasArg(true);
        org.apache.commons.cli.Option.Builder builder38 = builder34.numberOfArgs((-2));
        org.apache.commons.cli.Option.Builder builder39 = builder34.hasArg();
        // The following exception was thrown during execution in test generation
        try {
            option9.setType((java.lang.Object) builder39);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class org.apache.commons.cli.Option$Builder cannot be cast to class java.lang.Class (org.apache.commons.cli.Option$Builder is in unnamed module of loader 'app'; java.lang.Class is in module java.base of loader 'bootstrap')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0468");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        option9.setLongOpt("");
        option9.setArgName("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        option9.setDescription("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        java.lang.String str21 = option9.getKey();
        option9.setRequired(false);
        java.lang.Object obj24 = null;
        boolean boolean25 = option9.equals(obj24);
        boolean boolean26 = option9.isDeprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0469");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder5 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder7 = builder5.desc("[]");
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder10 = builder7.argName("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder7.required();
        org.apache.commons.cli.Option.Builder builder13 = builder11.longOpt("hi!");
        org.apache.commons.cli.Option option14 = builder13.get();
        int int15 = option14.getArgs();
        java.lang.String str16 = option14.getArgName();
        java.util.List<java.lang.String> strList17 = option14.getValuesList();
        java.lang.String str18 = option14.getValue();
        boolean boolean19 = option14.requiresArg();
        optionGroup0.setSelected(option14);
        java.util.List<java.lang.String> strList21 = option14.getValuesList();
        boolean boolean22 = option14.isDeprecated();
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(option14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "[]" + "'", str16, "[]");
        org.junit.Assert.assertNotNull(strList17);
        org.junit.Assert.assertNull(str18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(strList21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0470");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes6 = null;
        org.apache.commons.cli.Option.Builder builder7 = builder4.deprecated(deprecatedAttributes6);
        org.apache.commons.cli.Option.Builder builder9 = builder7.required(true);
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        java.lang.String str21 = option19.getLongOpt();
        boolean boolean22 = option19.hasOptionalArg();
        boolean boolean23 = option19.hasArgName();
        boolean boolean24 = option19.hasArg();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes25 = option19.getDeprecated();
        org.apache.commons.cli.Option.Builder builder26 = builder7.deprecated(deprecatedAttributes25);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "hi!" + "'", str21, "hi!");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(deprecatedAttributes25);
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0471");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option.Builder builder10 = builder8.numberOfArgs((-1));
        org.apache.commons.cli.Option.Builder builder12 = builder8.hasArg(true);
        org.apache.commons.cli.Option.Builder builder13 = builder8.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0472");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder5.hasArg();
        org.apache.commons.cli.Option.Builder builder7 = builder5.required();
        org.apache.commons.cli.Option.Builder builder8 = builder7.deprecated();
        org.apache.commons.cli.Option.Builder builder9 = builder7.valueSeparator();
        org.apache.commons.cli.Option.Builder builder11 = builder9.valueSeparator('#');
        org.apache.commons.cli.Option.Builder builder12 = builder9.required();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0473");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArg(true);
        org.apache.commons.cli.Option.Builder builder9 = builder2.desc("[]");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option10 = builder9.build();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Either opt or longOpt must be specified");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0474");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        java.lang.Object obj15 = option9.clone();
        java.lang.String[] strArray16 = option9.getValues();
        option9.setLongOpt("Option 'null''': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertNotNull(obj15);
        org.junit.Assert.assertEquals(obj15.toString(), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.lang.String.valueOf(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertEquals(java.util.Objects.toString(obj15), "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNull(strArray16);
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0475");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        optionGroup0.setRequired(false);
        org.apache.commons.cli.Option option5 = null;
        optionGroup0.setSelected(option5);
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder10.argName("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder10.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("hi!");
        org.apache.commons.cli.Option option17 = builder16.get();
        int int18 = option17.getArgs();
        java.lang.String str19 = option17.getArgName();
        java.util.List<java.lang.String> strList20 = option17.getValuesList();
        java.lang.String str21 = option17.getValue();
        boolean boolean22 = option17.requiresArg();
        java.lang.String str23 = option17.getKey();
        optionGroup0.setSelected(option17);
        optionGroup0.setRequired(false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertNotNull(strList20);
        org.junit.Assert.assertNull(str21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0476");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isRequired();
        boolean boolean6 = optionGroup0.isSelected();
        java.lang.String str7 = optionGroup0.getSelected();
        org.apache.commons.cli.Option.Builder builder8 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder10 = builder8.desc("[]");
        org.apache.commons.cli.Option.Builder builder11 = builder10.deprecated();
        org.apache.commons.cli.Option.Builder builder13 = builder10.argName("[]");
        org.apache.commons.cli.Option.Builder builder14 = builder10.required();
        org.apache.commons.cli.Option.Builder builder16 = builder14.longOpt("hi!");
        org.apache.commons.cli.Option option17 = builder16.get();
        int int18 = option17.getArgs();
        java.lang.String str19 = option17.getArgName();
        option17.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder22 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder24 = builder22.desc("[]");
        org.apache.commons.cli.Option.Builder builder25 = builder24.deprecated();
        org.apache.commons.cli.Option.Builder builder27 = builder24.argName("[]");
        org.apache.commons.cli.Option.Builder builder28 = builder24.required();
        org.apache.commons.cli.Option.Builder builder30 = builder28.longOpt("hi!");
        org.apache.commons.cli.Option option31 = builder30.get();
        int int32 = option31.getArgs();
        java.lang.String[] strArray33 = option31.getValues();
        boolean boolean34 = option17.equals((java.lang.Object) strArray33);
        java.util.List<java.lang.String> strList35 = option17.getValuesList();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes36 = option17.getDeprecated();
        optionGroup0.setSelected(option17);
        java.util.Collection<java.lang.String> strCollection38 = optionGroup0.getNames();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(option17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[]" + "'", str19, "[]");
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(option31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + (-1) + "'", int32 == (-1));
        org.junit.Assert.assertNull(strArray33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(strList35);
        org.junit.Assert.assertNotNull(deprecatedAttributes36);
        org.junit.Assert.assertNotNull(strCollection38);
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0477");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        boolean boolean1 = optionGroup0.isSelected();
        boolean boolean2 = optionGroup0.isSelected();
        java.lang.String str3 = optionGroup0.getSelected();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0478");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        java.lang.String str22 = option9.getOpt();
        option9.setRequired(true);
        java.lang.String str25 = option9.getOpt();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNull(str22);
        org.junit.Assert.assertNull(str25);
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0479");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.valueSeparator();
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder4);
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0480");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        org.apache.commons.cli.OptionGroup optionGroup11 = new org.apache.commons.cli.OptionGroup();
        optionGroup11.setRequired(false);
        java.lang.String str14 = optionGroup11.getSelected();
        boolean boolean15 = optionGroup11.isRequired();
        boolean boolean16 = optionGroup11.isRequired();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection17 = optionGroup11.getOptions();
        java.util.Collection<java.lang.String> strCollection18 = optionGroup11.getNames();
        boolean boolean19 = option9.equals((java.lang.Object) strCollection18);
        option9.setDescription("[]");
        java.util.List<java.lang.String> strList22 = option9.getValuesList();
        int int23 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNull(str14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(optionCollection17);
        org.junit.Assert.assertNotNull(strCollection18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 104 + "'", int23 == 104);
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0481");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        option9.setDescription("hi!");
        java.lang.String str17 = option9.getDescription();
        option9.setValueSeparator(' ');
        boolean boolean20 = option9.acceptsArg();
        java.util.List<java.lang.String> strList21 = option9.getValuesList();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strList21);
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0482");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        boolean boolean10 = option9.acceptsArg();
        boolean boolean11 = option9.hasLongOpt();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes12 = option9.getDeprecated();
        option9.clearValues();
        java.lang.String str15 = option9.getValue("hi!");
        java.lang.String str16 = option9.getSince();
        // The following exception was thrown during execution in test generation
        try {
            option9.processValue("Option 'null''': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: NO_ARGS_ALLOWED");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(deprecatedAttributes12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "hi!" + "'", str15, "hi!");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0483");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        java.util.List<java.lang.String> strList12 = option9.getValuesList();
        java.lang.String str13 = option9.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes14 = option9.getDeprecated();
        boolean boolean15 = option9.hasOptionalArg();
        boolean boolean16 = option9.hasValueSeparator();
        java.lang.String str17 = option9.getArgName();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNull(str13);
        org.junit.Assert.assertNotNull(deprecatedAttributes14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0484");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option3 = new org.apache.commons.cli.Option("[--hi! []]", false, "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0485");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        boolean boolean5 = optionGroup0.isSelected();
        boolean boolean6 = optionGroup0.isRequired();
        java.util.Collection<java.lang.String> strCollection7 = optionGroup0.getNames();
        java.util.Collection<java.lang.String> strCollection8 = optionGroup0.getNames();
        org.apache.commons.cli.Option option9 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.OptionGroup optionGroup10 = optionGroup0.addOption(option9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.commons.cli.Option.getKey()\" because \"option\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strCollection7);
        org.junit.Assert.assertNotNull(strCollection8);
    }

    @Test
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0486");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "Option 'null''': Deprecated", false, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0487");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<java.lang.String> strCollection3 = optionGroup0.getNames();
        boolean boolean4 = optionGroup0.isSelected();
        org.junit.Assert.assertNotNull(strCollection3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0488");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        boolean boolean4 = optionGroup0.isRequired();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection7 = optionGroup0.getOptions();
        java.lang.String str8 = optionGroup0.toString();
        org.apache.commons.cli.Option.Builder builder9 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder11 = builder9.desc("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder11.deprecated();
        org.apache.commons.cli.Option.Builder builder14 = builder11.argName("[]");
        org.apache.commons.cli.Option.Builder builder15 = builder11.required();
        org.apache.commons.cli.Option.Builder builder17 = builder15.longOpt("hi!");
        org.apache.commons.cli.Option option18 = builder17.get();
        int int19 = option18.getArgs();
        option18.setValueSeparator(' ');
        boolean boolean22 = option18.hasLongOpt();
        java.lang.String str23 = option18.getKey();
        java.lang.String str24 = option18.getArgName();
        optionGroup0.setSelected(option18);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean27 = option18.addValue("[]");
            org.junit.Assert.fail("Expected exception of type java.lang.UnsupportedOperationException; message: The addValue method is not intended for client use. Subclasses should use the processValue method instead.");
        } catch (java.lang.UnsupportedOperationException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(optionCollection7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "[]" + "'", str8, "[]");
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(option18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "hi!" + "'", str23, "hi!");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "[]" + "'", str24, "[]");
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0489");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.longOpt("[]");
        org.apache.commons.cli.Option.Builder builder7 = builder5.required(true);
        org.apache.commons.cli.Option.Builder builder8 = builder7.hasArg();
        org.apache.commons.cli.Option.Builder builder9 = builder8.hasArgs();
        org.apache.commons.cli.Option option10 = builder9.get();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(option10);
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0490");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[--hi! []]", "[ Option null  Deprecated [ARG] :: [] :: class org.apache.commons.cli.OptionGroup ]", true, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0491");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.util.Collection<org.apache.commons.cli.Option> optionCollection3 = optionGroup0.getOptions();
        java.lang.String str4 = optionGroup0.toString();
        java.lang.String str5 = optionGroup0.getSelected();
        java.util.Collection<java.lang.String> strCollection6 = optionGroup0.getNames();
        java.lang.String str7 = optionGroup0.getSelected();
        optionGroup0.setRequired(true);
        org.apache.commons.cli.Option.Builder builder10 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder12 = builder10.desc("[]");
        org.apache.commons.cli.Option.Builder builder13 = builder12.deprecated();
        org.apache.commons.cli.Option.Builder builder15 = builder12.argName("[]");
        org.apache.commons.cli.Option.Builder builder16 = builder12.required();
        org.apache.commons.cli.Option.Builder builder18 = builder16.longOpt("hi!");
        org.apache.commons.cli.Option option19 = builder18.get();
        int int20 = option19.getArgs();
        java.lang.String str21 = option19.getArgName();
        java.util.List<java.lang.String> strList22 = option19.getValuesList();
        java.lang.String str23 = option19.getValue();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes24 = option19.getDeprecated();
        boolean boolean25 = option19.hasOptionalArg();
        option19.setLongOpt("[]");
        boolean boolean28 = option19.hasArg();
        char char29 = option19.getValueSeparator();
        org.apache.commons.cli.OptionGroup optionGroup30 = optionGroup0.addOption(option19);
        org.junit.Assert.assertNotNull(optionCollection3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "[]" + "'", str4, "[]");
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertNotNull(strCollection6);
        org.junit.Assert.assertNull(str7);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(option19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "[]" + "'", str21, "[]");
        org.junit.Assert.assertNotNull(strList22);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNotNull(deprecatedAttributes24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + char29 + "' != '" + '\000' + "'", char29 == '\000');
        org.junit.Assert.assertNotNull(optionGroup30);
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0492");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option4 = new org.apache.commons.cli.Option("[ Option null hi! Deprecated :: [] :: class java.lang.String ]", "[]", false, "Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Illegal option name '['.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0493");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option option2 = new org.apache.commons.cli.Option("Option 'null''hi!': Deprecated", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0494");
        org.apache.commons.cli.OptionGroup optionGroup0 = new org.apache.commons.cli.OptionGroup();
        optionGroup0.setRequired(false);
        java.lang.String str3 = optionGroup0.getSelected();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection4 = optionGroup0.getOptions();
        java.util.Collection<org.apache.commons.cli.Option> optionCollection5 = optionGroup0.getOptions();
        boolean boolean6 = optionGroup0.isSelected();
        org.junit.Assert.assertNull(str3);
        org.junit.Assert.assertNotNull(optionCollection4);
        org.junit.Assert.assertNotNull(optionCollection5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0495");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        option9.setValueSeparator('\000');
        boolean boolean17 = option9.hasArg();
        java.lang.String str19 = option9.getValue("[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        int int20 = option9.getId();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str19, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 104 + "'", int20 == 104);
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0496");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.clearValues();
        option9.clearValues();
        java.lang.String str19 = option9.getOpt();
        int int20 = option9.getArgs();
        java.lang.String str22 = option9.getValue(10);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
        org.junit.Assert.assertNull(str19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNull(str22);
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0497");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder6 = builder2.numberOfArgs((int) (short) -1);
        org.apache.commons.cli.Option.Builder builder7 = builder2.hasArgs();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.cli.Option.Builder builder9 = builder7.option("Option 'null''hi!': Deprecated");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The option 'Option 'null''hi!': Deprecated' contains an illegal character : ' '.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0498");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        org.apache.commons.cli.OptionGroup optionGroup10 = new org.apache.commons.cli.OptionGroup();
        boolean boolean11 = optionGroup10.isSelected();
        boolean boolean12 = optionGroup10.isSelected();
        boolean boolean13 = option9.equals((java.lang.Object) optionGroup10);
        java.lang.String str14 = option9.getDescription();
        java.lang.String str16 = option9.getValue((int) 'a');
        option9.setValueSeparator('a');
        option9.setRequired(false);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "[]" + "'", str14, "[]");
        org.junit.Assert.assertNull(str16);
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0499");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes3 = null;
        org.apache.commons.cli.Option.Builder builder4 = builder2.deprecated(deprecatedAttributes3);
        org.apache.commons.cli.Option.Builder builder5 = builder4.hasArg();
        org.apache.commons.cli.Option.Builder builder6 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder8 = builder6.desc("[]");
        org.apache.commons.cli.Option.Builder builder9 = builder8.deprecated();
        org.apache.commons.cli.Option.Builder builder11 = builder8.argName("[]");
        org.apache.commons.cli.Option.Builder builder12 = builder8.required();
        org.apache.commons.cli.Option.Builder builder14 = builder12.longOpt("hi!");
        org.apache.commons.cli.Option option15 = builder14.get();
        int int16 = option15.getArgs();
        java.lang.String str17 = option15.getArgName();
        option15.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder20 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder22 = builder20.desc("[]");
        org.apache.commons.cli.Option.Builder builder23 = builder22.deprecated();
        org.apache.commons.cli.Option.Builder builder25 = builder22.argName("[]");
        org.apache.commons.cli.Option.Builder builder26 = builder22.required();
        org.apache.commons.cli.Option.Builder builder28 = builder26.longOpt("hi!");
        org.apache.commons.cli.Option option29 = builder28.get();
        int int30 = option29.getArgs();
        java.lang.String[] strArray31 = option29.getValues();
        boolean boolean32 = option15.equals((java.lang.Object) strArray31);
        java.lang.String str33 = option15.toString();
        org.apache.commons.cli.DeprecatedAttributes deprecatedAttributes34 = option15.getDeprecated();
        org.apache.commons.cli.Option.Builder builder35 = builder5.deprecated(deprecatedAttributes34);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(option15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "[]" + "'", str17, "[]");
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(option29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
        org.junit.Assert.assertNull(strArray31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "[ Option null hi! Deprecated :: [] :: class java.lang.String ]" + "'", str33, "[ Option null hi! Deprecated :: [] :: class java.lang.String ]");
        org.junit.Assert.assertNotNull(deprecatedAttributes34);
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "OptionGroupRandoopTest0.test0500");
        org.apache.commons.cli.Option.Builder builder0 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder2 = builder0.desc("[]");
        org.apache.commons.cli.Option.Builder builder3 = builder2.deprecated();
        org.apache.commons.cli.Option.Builder builder5 = builder2.argName("[]");
        org.apache.commons.cli.Option.Builder builder6 = builder2.required();
        org.apache.commons.cli.Option.Builder builder8 = builder6.longOpt("hi!");
        org.apache.commons.cli.Option option9 = builder8.get();
        int int10 = option9.getArgs();
        java.lang.String str11 = option9.getArgName();
        option9.setValueSeparator('#');
        org.apache.commons.cli.Option.Builder builder14 = org.apache.commons.cli.Option.builder();
        org.apache.commons.cli.Option.Builder builder16 = builder14.desc("[]");
        org.apache.commons.cli.Option.Builder builder17 = builder16.deprecated();
        org.apache.commons.cli.Option.Builder builder19 = builder16.argName("[]");
        org.apache.commons.cli.Option.Builder builder20 = builder16.required();
        org.apache.commons.cli.Option.Builder builder22 = builder20.longOpt("hi!");
        org.apache.commons.cli.Option option23 = builder22.get();
        int int24 = option23.getArgs();
        java.lang.String[] strArray25 = option23.getValues();
        boolean boolean26 = option9.equals((java.lang.Object) strArray25);
        java.util.List<java.lang.String> strList27 = option9.getValuesList();
        boolean boolean28 = option9.hasArg();
        option9.setDescription("Option 'null''hi!': Deprecated");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(option9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "[]" + "'", str11, "[]");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(option23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNull(strArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(strList27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }
}

